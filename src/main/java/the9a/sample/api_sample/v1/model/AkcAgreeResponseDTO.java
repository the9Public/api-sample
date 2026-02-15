package the9a.sample.api_sample.v1.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Schema ( description = "ORG 동의 반환값" )
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcAgreeResponseDTO {

	@Schema ( description = "이용기관 로그인 아이디", example = "", maxLength = 22 )
	private String agcyId;
	@Schema ( description = "사업자번호(숫자 10자리)", example = "", maxLength = 10 )
	private String mbsrId;
	@Schema ( description = "유효기간 시작일(yyyyMMdd)", example = "", maxLength = 8 )
	private String strtDate;
	@Schema ( description = "유효기간 마지막일(yyyyMMdd)", example = "", maxLength = 8 )
	private String endDate;
	@Schema ( description = "결과 메시지", example = "" )
	private String msg;

}
