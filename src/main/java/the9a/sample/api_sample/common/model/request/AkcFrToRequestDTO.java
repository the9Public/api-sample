package the9a.sample.api_sample.common.model.request;

import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Schema(description = "akc From To 요청모델")
@Alias("AkcFrToRequestDTO")
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@SuperBuilder
public class AkcFrToRequestDTO extends AkcPageRequestDTO
//implements AkcDefaultRequestInterface 
{

	@Schema(description = "가맹점번호", example = "12345611111", maxLength = 12)
	private String merchantNo;
	@Schema(description = "조회 시작일(yyyyMMdd)", example = "20260101", maxLength = 8)
	private String startDate;
	@Schema(description = "조회 종료일(yyyyMMdd) * 조회시작일의 yyyyMM과 조회종료일의 yyyyMM 은 같아야 함( 정의)", example = "20260131", maxLength = 8)
	private String endDate;

}
