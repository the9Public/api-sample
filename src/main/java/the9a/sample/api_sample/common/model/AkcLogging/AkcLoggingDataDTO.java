package the9a.sample.api_sample.common.model.AkcLogging;

import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Schema ( description = "데이터 로깅" )
@Alias ( "AkcLoggingDataDTO" )
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcLoggingDataDTO {

	@Schema ( description = "작업번호", example = "1", maxLength = 19 )
	private Long jobNo;
	@Schema ( description = "사업자번호", example = "1238912345", maxLength = 10 )
	private String bizrNo;
	@Schema ( description = "요청 JSON", example = "{\"aaa\":\"bbb\"}" )
	private byte[] reqData;
	@Schema ( description = "연결 예외발생 여부", example = "N", maxLength = 1 )
	private String conExcptYn;
	@Schema ( description = "연결 예외 JSON", example = "{\"aaa\":\"bbb\"}" )
	private byte[] conExcptData;
	@Schema ( description = "응답 JSON", example = "{\"aaa\":\"bbb\"}" )
	private byte[] resData;
	@Schema ( description = "로그인 아이디", example = "dddwwwwaaaahhhhnnn", maxLength = 30 )
	private String loginId;

}
