package the9a.sample.api_sample.batch;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.batch.mapper.AkcBatchMapper;
import the9a.sample.api_sample.batch.mapper.AkcLogCleanMapper;
import the9a.sample.api_sample.batch.model.AkcBatchTargetDTO;
import the9a.sample.api_sample.batch.service.AkcBatchOrgDataLoadService;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.v1.model.AkcResultResponseDTO;
import the9a.sample.api_sample.v1.service.AksV1ORGConnector;

@Service
@Slf4j
@ConditionalOnProperty(prefix = "service.akc", name = "is-batch-master", havingValue = "Y")
@Order(Ordered.LOWEST_PRECEDENCE)
public class BatchService implements ApplicationRunner {

	//// 데이터 적재 배치 수행가능여부
	private static Boolean DATA_LOAD_BATCH_RUNABLE = true;
	@Autowired
	AkcBatchMapper mapper;
	@Autowired
	AkcBatchOrgDataLoadService OrgDataLoadService;
	@Autowired
	AksV1ORGConnector ORGConn;

	/**
	 * 모든 요청이 준비되면 기동되자 마자 1회 실행해줌 (단. 모든 작업이 준비되고, 날짜세팅등 선행필요)
	 */
	@Override
	public void run(ApplicationArguments args) throws Exception {

		OrgDataLoadBatch();

	}

	/**
	 * <pre>
	 *	9시대 수행
	 *	
	 *	10분에 한번씩만 수행
	 * </pre>
	 *
	 */
	@Scheduled(cron = "0 0/10 9 * * *")
	public void scheduledTaskOn9H() {

		OrgDataLoadBatch();

	}

	/**
	 * <pre>
	 *	10시대 수행
	 *
	 *	20분에 한번씩 수행
	 * </pre>
	 *
	 */
	@Scheduled(cron = "0 0/20 10 * * *")
	public void scheduledTaskOn10H() {

		OrgDataLoadBatch();

	}

	/**
	 * <pre>
	 *	포괄 수행
	 *
	 *	1시간에 한번씩만 수행
	 * </pre>
	 *
	 */
	@Scheduled(cron = "0 0 11-23 * * *")
	public void scheduledTaskOnOthers() {

		OrgDataLoadBatch();

	}

	/**
	 * <pre>
	 *	데이터 적재 배치
	 * </pre>
	 * 
	 * @return : 수행여부
	 */
//	@Scheduled ( cron = "0 0/10 9-23 * * *" )
	public synchronized Boolean OrgDataLoadBatch() {

		if (!DATA_LOAD_BATCH_RUNABLE) {
			return false;
		}

		String methodName = "OrgDataLoadBatch";

		DATA_LOAD_BATCH_RUNABLE = false;

		try {
			log.info("START BATCH [{}]", methodName);
			/// WORK HERE!

			List<AkcBatchTargetDTO> list = mapper.getTarget();

			log.info("BATCH [{}] TARGET : {}", methodName, list.size());

			if (list.isEmpty()) {
				log.info("BATCH [{}] TARGET LIST IS EMPTY !");
				return true;
			}

			//  집계여부 먼저 확인
			AkcResultResponseDTO resultDto = ORGConn.result("BATCH_VALID", EnumReqOption.ON_BATCH, "0",
					Constants.TODAY_STRING);

			if (!"Y".equals(resultDto.getAuth()) || !"Y".equals(resultDto.getSOME2())
					|| !"Y".equals(resultDto.getSOME3())) {
				log.info("데이터가 아직 준비되지 않았습니다.");
				return true;
			}

			List<CompletableFuture<Void>> futures = new ArrayList<>();

			for (AkcBatchTargetDTO item : list) {
				log.debug("{}", item);
				futures.add(OrgDataLoadService.OrgDataLoad(item));
			}

			// Thread 작업종료 대기
			CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

			log.info("COMPLETE BATCH [{}]", methodName);
		} catch (ServiceException e) {

			switch (e.getCodeData()) {
			case NOT_READY_AUTH:
			case NOT_READY_SOME2:
			case NOT_READY_SOME3:
				log.info("데이터가 아직 준비되지 않았습니다. : {}", e.getErrMsg());
				break;
			default:
				throw e;
			}

		} finally {
			DATA_LOAD_BATCH_RUNABLE = true;
			log.info("END BATCH [{}]", methodName);
		}

		return true;

	}

	// 삭제 정책이 없으면 정보보호법에 따른 90일 - 대략적인 3개월
	@Value("${service.akc.remain_log_days.main:90}")
	private int remainLogTerm;
	@Value("${service.akc.remain_log_days.data:7}")
	private int remainLogDataTerm;
	@Autowired
	AkcLogCleanMapper logCleanMapper;

	@PostConstruct
	@Scheduled(cron = "0 0 0 * * SUN")
	public void logDelete() {

		String targetDate = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0)
				.minusDays(remainLogTerm).format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
		String targetDataDate = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0).withNano(0)
				.minusDays(remainLogDataTerm).format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

		try {
			logCleanMapper.delResHist(targetDate);
		} catch (Exception e) {
			log.error("FAILED DELETE API_ORG__RES_HIST", e);
		}

		try {
			logCleanMapper.delReqHist(targetDate);
		} catch (Exception e) {
			log.error("FAILED DELETE API_ORG__REQ_HIST", e);
		}

		try {
			logCleanMapper.delDataHist(targetDataDate);
		} catch (Exception e) {
			log.error("FAILED DELETE API_ORG__DATA_HIST", e);
		}

		log.info("BATCH logDelete is complete!");

	}

}
