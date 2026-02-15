package the9a.sample.api_sample.v1.service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;
import the9UtilPack.CommonLibrary;
import the9a.sample.api_sample.common.annotaion.DefaultSuccessResponse;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.exception.ErrorCodes;
import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.common.mapper.AkcAgreeMapper;
import the9a.sample.api_sample.common.mapper.AkcMemInfoMapper;
import the9a.sample.api_sample.common.model.AkcDataMergeAgreeDTO;
import the9a.sample.api_sample.common.model.AkcDefaultApiRequestDTO;
import the9a.sample.api_sample.common.model.AkcUserInfoWithBizrNoDTO;
import the9a.sample.api_sample.common.model.DefaultResponseDTO;
import the9a.sample.api_sample.common.service.AkcEfLoginValidService;
import the9a.sample.api_sample.model.commonItem.AkcMerInfoResponseItemDTO;
import the9a.sample.api_sample.v1.model.AkcCommonResponseDTO;

@Slf4j
@Service
public class AkcV1AgreeService {

	@Autowired
	AkcAgreeMapper sqlMapper;
	@Autowired
	AkcEfLoginValidService akcEfLoginValidService;
	@Autowired
	AksV1ORGConnector ORGConn;
	@Value("${service.akc.reject_bizrno}")
	private String rejectBizrNo;
	@Value("${service.enforce.bypass.id.prefix:}")
	private String efIdPrefix;
	@Autowired
	SqlSessionFactory sqlSessionFactory;

	/**
	 * <pre>
	 *	동의 처리
	 * </pre>
	 * 
	 * @param data      : 요청데이터
	 * @param reqOption : 요청유형
	 * @return
	 */
	@DefaultSuccessResponse
	@Transactional
	public DefaultResponseDTO agree(AkcDefaultApiRequestDTO data, EnumReqOption reqOption) {

		String bizrNo = data.getBizrNo();

		String loginId = akcEfLoginValidService.validLogin(data);
		// 처리 금지 사업자번호
		boolean isNotDiniedCorp = !Arrays.asList(StringUtils.split(rejectBizrNo, ",")).contains(bizrNo);

		AkcUserInfoWithBizrNoDTO userInfo = AkcUserInfoWithBizrNoDTO.builder()//
				.loginId(loginId)//
				.bizrNo(bizrNo)//
				.build();

		Integer cntAgreeCnt = sqlMapper.validAgree(userInfo);

		if (cntAgreeCnt > 0) {
			throw new ServiceException(ErrorCodes.AGREE_ALREADY, bizrNo);
		}

		try {
			sqlMapper.mergeAgree(new AkcDataMergeAgreeDTO().from(ORGConn.agree(bizrNo, loginId, reqOption), loginId));

			if (!loginId.startsWith(efIdPrefix) && isNotDiniedCorp)
				sqlMapper.insAgreeUser(userInfo);

			// MERINFO 등록 기능
			// 차후 분리 상황 발생시 해당 로직을 분리처리
			if (!isNotDiniedCorp) {
				AkcCommonResponseDTO<AkcMerInfoResponseItemDTO> merInfoData = ORGConn.merinfo(loginId, reqOption,
						bizrNo);
				int batchFlushSize = 500;
				List<AkcMerInfoResponseItemDTO> merInfoItemList = merInfoData.getItems();

				try (SqlSession sqlSession = sqlSessionFactory.openSession(ExecutorType.BATCH)) {
					AkcMemInfoMapper memInfoMapper = sqlSession.getMapper(AkcMemInfoMapper.class);
					memInfoMapper.delBizrNoMemInfo(bizrNo);

					for (int i = 0; i < merInfoItemList.size(); i++) {
						AkcMerInfoResponseItemDTO resItem = merInfoItemList.get(i);
						memInfoMapper.insMemInfo(resItem, loginId,
								CommonLibrary.dateToString(new Date(), "yyyyMMddHHmmss"));

						if (i > 0 && i % batchFlushSize == 0) {
							sqlSession.flushStatements();
						}

					}

					sqlSession.flushStatements();
				} catch (ServiceException e) {
					throw e;
				} catch (Exception e) {
					log.error("{}", bizrNo, e);
					throw new ServiceException(ErrorCodes.SQL_GENERAL_EXCEPTION, bizrNo);
				}

			}

		} catch (Exception e) {
			log.error("{}", bizrNo, e);
			throw new ServiceException(ErrorCodes.SQL_GENERAL_EXCEPTION, bizrNo);
		}

		return null;

	}

	/**
	 * <pre>
	 *	동의 철회
	 * </pre>
	 * 
	 * @param data      : 요청데이터
	 * @param reqOption : 요청유형
	 * @return
	 */
	@DefaultSuccessResponse
	@Transactional
	public DefaultResponseDTO disagree(AkcDefaultApiRequestDTO data, EnumReqOption reqOption) {

		String bizrNo = data.getBizrNo();

		Integer cntAgreeCnt = sqlMapper.validDisagree(bizrNo);

		if (cntAgreeCnt < 1) {
			throw new ServiceException(ErrorCodes.AGREE_NOT_USER, bizrNo);
		}

		String loginId = akcEfLoginValidService.validLogin(data);

		AkcUserInfoWithBizrNoDTO userInfo = AkcUserInfoWithBizrNoDTO.builder()//
				.loginId(loginId)//
				.bizrNo(bizrNo)//
				.build();

		try {
			// 먼저 회원 정보를 삭제
			sqlMapper.delAgreeUser(userInfo);

			// 하위 회원 이 없으면 최종 사업자번호 전체 API 사용 철회
			if (sqlMapper.getAgreeUserCnt(bizrNo) < 1) {

				// API 최종철회 방어 처리
				if (Arrays.asList(StringUtils.split(rejectBizrNo, ",")).contains(bizrNo)) {
					ErrorCodes state = ErrorCodes.AGREE_CANT_DISAGREE_CAUSE_PROTECTED_BIZRNO;
					return new DefaultResponseDTO(state.getErrorCode(), state.getErrorMsg(), "", bizrNo);
				}

				sqlMapper.mergeAgree(
						new AkcDataMergeAgreeDTO().from(ORGConn.disagree(bizrNo, loginId, reqOption), loginId));
			}

		} catch (Exception e) {
			log.error("{}", bizrNo, e);
			throw new ServiceException(ErrorCodes.SQL_GENERAL_EXCEPTION, bizrNo);
		}

		return null;

	}

	/**
	 * <pre>
	 *	동의여부 확인후 로그인 아이디 반환
	 * </pre>
	 * 
	 * @param data : AkcDefaultApiRequestDTO
	 * @return : 로그인 아이디
	 */
	public String validAgreeAndGetLoginId(AkcDefaultApiRequestDTO data, EnumReqOption reqOption) {

		String bizrNo = data.getBizrNo();
		String loginId = data.getEfLoginId();

		// 배치모드면 ! 인증통과
		if (EnumReqOption.ON_BATCH.equals(reqOption)) {
			return loginId;
		}

		loginId = akcEfLoginValidService.validLogin(data);

		// 강제로그인 접두면 인증통과
		if (loginId.startsWith(efIdPrefix)) {
			return loginId;
		}

		AkcUserInfoWithBizrNoDTO userInfo = AkcUserInfoWithBizrNoDTO.builder()//
				.loginId(loginId)//
				.bizrNo(bizrNo)//
				.build();

		Integer cntAgreeCnt = sqlMapper.validAgree(userInfo);

		if (cntAgreeCnt < 1) {
			throw new ServiceException(ErrorCodes.AGREE_NOT_AGREE_MEMBER, bizrNo);
		}

		return loginId;

	}

}
