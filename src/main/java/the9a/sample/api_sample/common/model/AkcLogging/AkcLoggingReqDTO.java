package the9a.sample.api_sample.common.model.AkcLogging;

import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Schema ( description = "요청 로깅" )
@Alias ( "AkcLoggingReqDTO" )
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcLoggingReqDTO {

	@Schema ( description = "작업번호", example = "1", maxLength = 19 )
	private Long jobNo;
	@Schema ( description = "사업자번호", example = "1238912345", maxLength = 10 )
	private String bizrNo;
	@Schema ( description = "요청 옵션", example = "2", maxLength = 1 )
	private String reqOpt;
	@Schema ( description = "API 식별자 right(,100)", example = "/req/aa", maxLength = 100 )
	private String apiId;
	@Schema ( description = "시작일", example = "20000101", maxLength = 8 )
	private String frDt;
	@Schema ( description = "종료일", example = "20001231", maxLength = 8 )
	private String toDt;
	@Schema ( description = "로그인 아이디", example = "dddwwwwaaaahhhhnnn", maxLength = 30 )
	private String loginId;

}
