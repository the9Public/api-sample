package the9a.sample.api_sample.v1.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "ORG 집계결과 조회 반환값")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcResultResponseDTO {

	@Schema(description = "날짜 및 시각(yyyy-MM-ddThh24:mi:ss.mmm)", example = "", maxLength = 25)
	private String timestamp;
	@Schema(description = "조회 날짜(yyyyMMdd)", example = "20260101", maxLength = 8)
	private String searchDate;
	@Schema(description = "HTTP 상태 코드", example = "200", maxLength = 3)
	private Integer status;
	@Schema(description = "승인 완료여부(Y:완료, N:미완료)", example = "Y", maxLength = 1)
	private String auth;
	@Schema(description = "Some2 완료여부(Y:완료, N:미완료)", example = "Y", maxLength = 1)
	private String SOME2;
	@Schema(description = "Some3 완료여부(Y:완료, N:미완료)", example = "Y", maxLength = 1)
	private String SOME3;

}
