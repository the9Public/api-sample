package the9a.sample.api_sample.common.exception;

public enum ErrorCodes {

	// GENERAL CODES
	SUCCESS("0000", "성공"),

	// 성공의 부류 SUCCESS
	// SCC
	SUCCESS_WITH_EMPTY_DATA("SCC-001", "대상건수가 없습니다."),

	// SYSTEM ERROR
	// SYS
	SYSTEM_NOT_FOUND_ERROR_CODES("SYS-E001", "에러메세지 정의를 찾을수 없습니다. 혹은 등록되지 않은 에러메세지 입니다."),
	SYSTEM_GENERIC_FAILED("SYS-E002", "시스템 구현 에러 입니다.", "제네릭 사용위반"),

	// SQL ERROR
	// SQL
	SQL_GENERAL_EXCEPTION("SQL-001", "데이터처리중 오류가 발생하였습니다.", "SQL EXCEPTION..."),

	// Valid EfLoginId ERROR
	// VEL
	VALID_EFLOGIN_ID_CANT_FOUND_PARAM("VEL-001", "login 검증에 실패하였습니다.", "값이 전달되지 않았습니다."),
	VALID_EFLOGIN_ID_TIME_LIMIT_OVER("VEL-002", "login 검증에 실패하였습니다.", "제한된 인증시간을 초과하였습니다."),
	VALID_EFLOGIN_ID_IS_WRONG_DATA("VEL-003", "login 검증에 실패하였습니다.", "잘못된 구성의 데이터입니다."),
	VALID_EFLOGIN_ID_CHECK_FAILED("VEL-004", "서비스 오류가 존재합니다.", ""),
	VALID_EFLOGIN_ID_IS_NOT_MEMBER("VEL-005", "해당하는 유효한 로그인 정보가 없습니다.", "테이블에서 데이터 찾지 못함"),

	// NOT READY ERROR
	// NRD
	NOT_READY_AUTH("NRD-AUTH", "요청일자에 대해 승인내역 집계가 준비중입니다.", "RESULT AUTH N"),
	NOT_READY_SOME2("NRD-SOME2", "요청일자에 대해 SOME2 집계가 준비중입니다.", "RESULT SOME2 N"),
	NOT_READY_SOME3("NRD-SOME3", "요청일자에 대해 SOME3 집계가 준비중입니다.", "RESULT SOME3 N"),

	// Agreement ERROR
	// AGR
	AGREE_ALREADY("AGR-001", "이미 동의한 회원입니다."), AGREE_NOT_USER("AGR-002", "회원여부를 확인할수 없습니다."),
	AGREE_NOT_AGREE_MEMBER("AGR-900", "동의하지 않은 회원입니다.", ""),
	AGREE_CANT_DISAGREE_CAUSE_PROTECTED_BIZRNO("AGR-909", "해당 사업자번호는 최종 철회를 할수 없는 사업자 번호입니다.",
			"service.akc.reject_bizrno properties 확인"),

	// ORG-HTTP-CONNECTION-FAILED
	// KHCF
	ORG_HTTP_CONNECTION_FAILED_GENERAL("KHCF-001", "통신이 실패하였습니다.", "ORG와의 통신실패 HTTP Status 200 아님"),

	// END OF CODE
	UNDEFINED_ERROR("E999", "예측되지 않은 오류가 발생하였습니다.");

	private final String code, errMsg, description;

	ErrorCodes(String code, String errMsg) {

		this(code, errMsg, "");

	}

	ErrorCodes(String code, String errMsg, String description) {

		this.code = code;
		this.errMsg = errMsg;
		this.description = description;

	}

	public String getErrorCode() {

		return code;

	}

	public String getErrorMsg() {

		return errMsg;

	}

	public String getDescription() {

		return description;

	}

}
