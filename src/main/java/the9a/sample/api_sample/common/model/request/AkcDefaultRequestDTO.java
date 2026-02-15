package the9a.sample.api_sample.common.model.request;

import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Schema(description = "akc기초요청모델")
@Alias("AkcDefaultRequestDTO")
@Data
@AllArgsConstructor
@SuperBuilder
@NoArgsConstructor
public class AkcDefaultRequestDTO implements AkcDefaultRequestInterface {

	@Schema(description = "ORG 발행 서비스 코드", example = "22525")
	private String service;
	@Schema(description = "사업자번호", example = "1111111111", maxLength = 3)
	private String businessNo;
	@Schema(description = "가맹점번호", example = "888888888", maxLength = 12)
	private String memNo;

}
