package the9a.sample.api_sample.batch;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.batch.mapper.AkcBatchMapper;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.common.util.ResultReadyStatusSupport;


@Service
@Slf4j
public class BatchAlwaysService {

	@Autowired
	AkcBatchMapper batchMapper;

	/**
	 * <pre>
	 *	오늘 날짜 설정
	 * </pre>
	 *
	 */
	@PostConstruct
	@Scheduled ( cron = "0 0 0 * * *" )
	public void setSystemDates() {

		// 배치 허용 상태를 모두 해제해줌
		ResultReadyStatusSupport.READY_AUTH.set(false);
		ResultReadyStatusSupport.READY_SOME2.set(false);
		ResultReadyStatusSupport.READY_SOME3.set(false);

		Constants.TODAY_LOCALDATE = LocalDate.now();
		Constants.TODAY_STRING = Constants.TODAY_LOCALDATE.format(Constants.DEFAULT_DATE_TIME_FORMATTER);
		Constants.YESTERDAY_STRING = Constants.TODAY_LOCALDATE.minusDays(1).format(Constants.DEFAULT_DATE_TIME_FORMATTER);

		// 7월 이전이면 작년 1월 1일, 7월부터 올해 1월 1일
		int targetYear = ( Constants.TODAY_LOCALDATE.getMonth().getValue() < Month.JULY.getValue() ) ? Constants.TODAY_LOCALDATE.getYear() - 1
			: Constants.TODAY_LOCALDATE.getYear();
		Constants.BATCH_EMPTY_TARGET_DATE_STRING = LocalDate.of(targetYear, Month.JANUARY, 1).format(DateTimeFormatter.ofPattern("yyyyMMdd"));
		Constants.NEAR_WORKING_DATE = batchMapper.getNearWorkDay(Constants.TODAY_STRING);
		log.warn("OK System Time is Now on : {}", Constants.TODAY_STRING);

	}

}
