package the9a.sample.api_sample.common.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.common.model.DefaultResponseDTO;


@Slf4j
@Data
@AllArgsConstructor
@EqualsAndHashCode ( callSuper = true )
public class ServiceException extends RuntimeException {

	private static final long serialVersionUID = -2066326654841450518L;
	private String
//	errCode = "", errMsg = "", 
	devSerial = "", devMsg = "";
	private ErrorCodes codeData;

	/**
	 * <pre>
	 * 	오류코드에 지정된 메세지 등록
	 * </pre>
	 * 
	 * @param errCode : 발생오류 코드
	 */
	public ServiceException(ErrorCodes code) {

		codeData = code;

	}

	/**
	 * <pre>
	 * 	오류코드에 지정된 메세지 등록
	 *  개발오류 메세지 등록
	 * </pre>
	 * 
	 * @param errCode     : 발생오류 코드
	 * @param debugSerial : 디버깅용 시리얼
	 */
	public ServiceException(ErrorCodes code, String debugSerial) {

		this(code);
		this.devSerial = debugSerial;

	}

	/**
	 * <pre>
	 * 	오류코드에 지정된 메세지 등록
	 *  개발오류 메세지 등록
	 * </pre>
	 * 
	 * @param errCode     : 발생오류 코드
	 * @param debugSerial : 디버깅용 시리얼
	 * @param debugMsg    : 디버깅 메세지
	 */
	public ServiceException(ErrorCodes code, String debugSerial, String devMsg) {

		this(code, debugSerial);
		this.devMsg = devMsg;

	}

	/**
	 * <pre>
	 *	코드 인자 획득
	 * </pre>
	 * 
	 * @return : 코드값
	 */
	public ErrorCodes getCodeData() {

		return codeData;

	}

	/**
	 * <pre>
	 *	에러코드 획득
	 * </pre>
	 * 
	 * @return : 에러코드
	 */
	public String getErrCode() {

		return codeData.getErrorCode();

	}

	/**
	 * <pre>
	 *	에러메세지 획득
	 * </pre>
	 * 
	 * @return : 에러메세지
	 */
	public String getErrMsg() {

		return codeData.getErrorMsg();

	}

	/**
	 * <pre>
	 * 	응답결과에 Exception을 맵핑
	 * </pre>
	 * 
	 * @param res : 응답결과
	 */
	public void toResponse(DefaultResponseDTO res) {

		res.setDevMsg(this.devMsg);
		res.setDevSerial(this.devSerial);
		res.setErrCode(codeData.getErrorCode());
		res.setErrMsg(codeData.getErrorMsg());

	}

}
