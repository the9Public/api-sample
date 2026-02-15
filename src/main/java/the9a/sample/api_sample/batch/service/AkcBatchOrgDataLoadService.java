package the9a.sample.api_sample.batch.service;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Semaphore;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.batch.mapper.AkcBatchMapper;
import the9a.sample.api_sample.batch.mapper.AkcOrgDataLoadCommonMapperInterface;
import the9a.sample.api_sample.batch.model.AkcBatchTargetDTO;
import the9a.sample.api_sample.common.component.ShutdownChecker;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.common.mapper.AkcAgreeMapper;
import the9a.sample.api_sample.common.model.AkcUserInfoDTO;
import the9a.sample.api_sample.common.model.AkcUserInfoWithBizrNoDTO;
import the9a.sample.api_sample.common.service.AkcBatchExecutorInterface;

@Service
@Slf4j
@RequiredArgsConstructor
public class AkcBatchOrgDataLoadService {

	/// THREAD 허용
	private final Semaphore limitSpr = new Semaphore(10);

	// 빈 이름(id)을 키로 하여 모든 구현체를 주입받음
	private final Map<String, AkcBatchExecutorInterface> serviceMap;
	private final Map<String, AkcOrgDataLoadCommonMapperInterface> mapperMap;
	@Autowired
	AkcAgreeMapper agreeMapper;
	@Autowired
	AkcBatchMapper batchMapper;

	/// 배치유형
	private enum EnumBatchType {

		AUTH("akcV1DataAuthService", "akcOrgDataLoadAuthBatchMapper"),
		SOME2("akcV1DataSOME2Service", "akcOrgDataLoadSOME2BatchMapper"),
		SOME3("akcV1DataSOME3Service", "akcOrgDataLoadSOME3BatchMapper");

		private final String beanName;
		private final String mapperName;

		EnumBatchType(String beanName, String mapperName) {

			this.beanName = beanName;
			this.mapperName = mapperName;

		}

		public String getBeanName() {

			return beanName;

		}

		public String getMapperName() {

			return mapperName;

		}

	}

	/**
	 * <pre>
	 *	데이터 적재
	 * </pre>
	 * 
	 * @param item : 대상
	 */
	@Async("akcBatchPool")
	public CompletableFuture<Void> OrgDataLoad(AkcBatchTargetDTO item) {

		boolean acquired = false;

		// THREAD 잠김 대기
		try {
			limitSpr.acquire();
			acquired = true;
			log.debug("Runnnig On Thread .. {}", Thread.currentThread());

			boolean isAuthSkip = Constants.TODAY_STRING.equals(item.getLstAuthDt()), // 승인
					isSOME2Skip = Constants.TODAY_STRING.equals(item.getLstSOME2Dt()), // 매입
					isSOME3Skip = Constants.TODAY_STRING.equals(item.getLstSOME3Dt());// 입금

			if (!isAuthSkip)
				try {
					process(item, EnumBatchType.AUTH);
				} catch (Exception e) {
					// ignore Silence...!
				}
			else
				log.debug("isAuthSkip : {}", item);

			if (!isSOME2Skip)
				try {
					process(item, EnumBatchType.SOME2);
				} catch (Exception e) {
					// ignore Silence...!
				}
			else
				log.debug("isSOME2Skip : {}", item);

			if (!isSOME3Skip)
				try {
					process(item, EnumBatchType.SOME3);
				} catch (Exception e) {
					// ignore Silence...!
				}
			else
				log.debug("isSOME3Skip : {}", item);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();

			// SHUTDOWN 인터럽트 무시
			if (!ShutdownChecker.isShuttingDown()) {
				log.warn("Interrupted", e);
			} else {
				log.debug("Thread Is DEAD! : {}", Thread.currentThread().threadId());
			}

		} finally {
			if (acquired)
				limitSpr.release(); // 허가 반납
		}

		return CompletableFuture.completedFuture(null);

	}

	/**
	 * <pre>
	 * process 처리기
	 * 
	 * 	-- 이곳에서의 fromDt 는 사업자 번호별 수집 기간의 시작일을 탐색하기 위해서 작업함, 즉 개개인별로 수집되는 것은 서비스별 상이할수 있음
	 * </pre>
	 * 
	 * @param item      : 대상
	 * @param batchType : 배치유형
	 * @return : 마지막 수집 기간
	 */
	private void process(AkcBatchTargetDTO item, EnumBatchType batchType) {

		// 마지막 데이터와 날짜 비교 (작은것은 연결)
		String fromDt = switch (batchType) {
		case AUTH:
			yield item.getLstAuthDt();
		case SOME2:
			yield item.getLstSOME2Dt();
		case SOME3:
			yield item.getLstSOME3Dt();
		};

		// 기존 이력이 없다면!
		List<AkcUserInfoDTO> datas = null;
		Set<String> userSet = agreeMapper.getAgreeUserList(item.getBizrNo());

		AkcOrgDataLoadCommonMapperInterface dataLoadMapper = mapperMap.get(batchType.getMapperName());

		// datas Filling! 전체 유저중 비어있는 유저는 채워줌
		{
			// 채워줄때 없던 유저는 신규 일수 있으므로...
			final String fromMapDt = Constants.BATCH_EMPTY_TARGET_DATE_STRING;

			datas = userSet.stream().map(loginId -> {
				// 기초 ITEM 에 없는 경우...
				// 신규 동의 유저는 기수집된 BSS 테이블 데이터를 조회
				List<AkcUserInfoDTO> dataItem = dataLoadMapper
						.getLstTrxDt(new HashSet<String>(Arrays.asList(new String[] { loginId })));

				AkcUserInfoDTO dto;

				if (dataItem.isEmpty()) {
					// BSS 도 없으면 그냥 신규
					dto = new AkcUserInfoDTO();
					dto.setLoginId(loginId);
					dto.setScrDt(fromMapDt);
				} else {
					// 단건 아이디 조회 했으므로 1건일수밖에 없음
					dto = dataItem.getFirst();
				}

				return dto;
			}).collect(Collectors.toList());
		}

		// 위에서 취합된 회원 정보를 이용하여 첫 수집일을 계산
		try {
			// 마지막 수집데이터로부터 시작
			fromDt = datas.stream().min(Comparator.comparing((AkcUserInfoDTO dto) -> {
				String date = dto.getScrDt();
				return (date == null || date.isEmpty()) ? Constants.BATCH_EMPTY_TARGET_DATE_STRING : date;
			})).map(AkcUserInfoDTO::getScrDt) // 값이 있다면 getScrDt()를 수행
					.orElse(Constants.BATCH_EMPTY_TARGET_DATE_STRING); // 값이 없다면 기본값 처리
		} catch (Exception e) {
			log.error("{} SqlException", batchType.name(), e);
			throw e;
		}

		if (StringUtils.isBlank(fromDt) || Constants.BATCH_EMPTY_TARGET_DATE_STRING.equals(fromDt)) {
			fromDt = Constants.BATCH_EMPTY_TARGET_DATE_STRING;
		}

		// 마지막 수집데이터도 오늘이면 굳이 필요 없으니!
		if (fromDt.compareTo(Constants.TODAY_STRING) > 0) {
			log.debug("{} fromDt : {} 가 오늘의 날짜 [{}] 이후입니다.", batchType.name(), fromDt, Constants.TODAY_STRING);
			return;
		}

		// 어제 수행일과 같다면
		if (fromDt.equals(Constants.YESTERDAY_STRING))
			// 가까운 근로일로 설정
			fromDt = Constants.NEAR_WORKING_DATE;

		AkcFrToApiRequestDTO reqData = AkcFrToApiRequestDTO.builder().bizrNo(item.getBizrNo()) //
				.efLoginId("BATCH")//
				.startDate(fromDt)//
				.endDate(Constants.TODAY_STRING)//
				.build();

		log.info("BATCH_DATA : {}", reqData);

		AkcBatchExecutorInterface service = serviceMap.get(batchType.getBeanName());

		try {

			if (service.batchExecute(reqData, datas)) {
				// 배치가 1건 이상 처리되었다면?

				for (AkcUserInfoDTO data : datas) {
					AkcUserInfoWithBizrNoDTO userData = AkcUserInfoWithBizrNoDTO.builder().bizrNo(item.getBizrNo())
							.loginId(data.getLoginId()).scrDt(Constants.TODAY_STRING).build();

					// 데이터 갱신
					dataLoadMapper.updLstScpDt(userData);
				}

			}

		} catch (Exception e) {
			log.error("{} ExecuteException", batchType.name(), e);
			throw e;
		}

		return;

	}

}
