package the9a.sample.api_sample.common.constant;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Constants {

	/// TABLE 의 SRC_ORG 셋업
	public final static String SRC_ORG = "ORG";
	public static String TODAY_STRING = "";
	public static String YESTERDAY_STRING = "";
	public static LocalDate TODAY_LOCALDATE = LocalDate.now();
	public static String BATCH_EMPTY_TARGET_DATE_STRING = "00010101";
	public static final DateTimeFormatter DEFAULT_DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");
	public static String NEAR_WORKING_DATE = "";
}
