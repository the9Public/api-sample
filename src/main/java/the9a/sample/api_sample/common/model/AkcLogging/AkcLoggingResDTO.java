package the9a.sample.api_sample.common.model.AkcLogging;

import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Schema ( description = "응답 로깅" )
@Alias ( "AkcLoggingResDTO" )
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcLoggingResDTO {

	@Schema ( description = "작업번호", example = "1", maxLength = 19 )
	private Long jobNo;
	@Schema ( description = "사업자번호", example = "1238912345", maxLength = 10 )
	private String bizrNo;
	@Schema ( description = "타임스탬프", example = "1234567890123456798", maxLength = 25 )
	private String timestamp;
	@Schema ( description = "http response status", example = "200", maxLength = 3 )
	private String status;
	@Schema ( description = "로그인 아이디", example = "dddwwwwaaaahhhhnnn", maxLength = 30 )
	private String loginId;

}
