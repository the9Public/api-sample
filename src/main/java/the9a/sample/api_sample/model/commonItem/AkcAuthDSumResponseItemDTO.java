package the9a.sample.api_sample.model.commonItem;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import the9a.sample.api_sample.util.jsonDeserialize.StringTrimDeserializer;


@Schema ( description = "ORG 승인내역 일별 조회 상세 반환값" )
@AllArgsConstructor
@NoArgsConstructor
@Data
@SuperBuilder
public class AkcAuthDSumResponseItemDTO implements AkcCommonItemInterface {

	@Schema ( description = "승인날짜(yyyyMMdd)", example = "20260101", maxLength = 8 )
	private String stdDate;
	@Schema ( description = "카드사 코드", example = "01", maxLength = 2 )
	private String cardCo;
	@Schema ( description = "가맹점번호", example = "123651234511", maxLength = 12 )
	@JsonDeserialize ( using = StringTrimDeserializer.class )
	private String merNo;
	@Schema ( description = "사업자번호", example = "1236512345", maxLength = 10 )
	private String buzNo;
	@Schema ( description = "거래건수", example = "1120", maxLength = 4 )
	private Integer trnsCnt;
	@Schema ( description = "거래총금액", example = "81908089", maxLength = 16 )
	private Long trnsAmt;
	@Schema ( description = "승인건수", example = "1120", maxLength = 16 )
	private Integer authCnt;
	@Schema ( description = "승인금액", example = "81908089", maxLength = 16 )
	private Long authAmt;
	@Schema ( description = "승인취소건수", example = "1120", maxLength = 16 )
	private Integer cnclCnt;
	@Schema ( description = "승인취소총금액", example = "81908089", maxLength = 16 )
	private Long cnclAmt;

}
