package the9a.sample.api_sample.batch.model;

import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "배치대상")
@Alias("AkcBatchTargetDTO")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcBatchTargetDTO {

	@Schema(description = "사업자번호", example = "1231254321", maxLength = 10)
	private String bizrNo;
	@Schema(description = "마지막 승인수집일", example = "20201101", maxLength = 8)
	private String lstAuthDt;
	@Schema(description = "마지막 Some2수집일", example = "", maxLength = 8)
	private String lstSOME2Dt;
	@Schema(description = "마지막 Some3수집일", example = "", maxLength = 8)
	private String lstSOME3Dt;

}
