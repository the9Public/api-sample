package the9a.sample.api_sample.model.commonItem;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import the9a.sample.api_sample.util.jsonDeserialize.StringTrimDeserializer;


@Schema ( description = "ORG SOME3조회 상세 반환값" )
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AkcSOME3ResponseItemDTO implements AkcCommonItemInterface {

	@Schema ( description = "사업자번호", example = "1236512345", maxLength = 10 )
	private String buzNo;
	@Schema ( description = "카드사 코드", example = "01", maxLength = 2 )
	private String cardCo;
	@Schema ( description = "가맹점번호", example = "123651234511", maxLength = 12 )
	@JsonDeserialize ( using = StringTrimDeserializer.class )
	private String merNo;
	@Schema ( description = "총 매출금액", example = "88880000", maxLength = 15 )
	private Long SOME2Amt;
	@Schema ( description = "수수료 합계", example = "88880000", maxLength = 15 )
	private Long fee;
	@Schema ( description = "보류(상계)금액", example = "88880000", maxLength = 15 )
	private Long rsvAmt;
	@Schema ( description = "보류해제 금액", example = "88880000", maxLength = 15 )
	private Long rsvRlsAmt;
	@Schema ( description = "오류재입금금액", example = "88880000", maxLength = 15 )
	private Long reRcpAmt;
	@Schema ( description = "입금예정금액", example = "88880000", maxLength = 15 )
	private Long rcpScdAmt;
	@Schema ( description = "매출건수", example = "88880000", maxLength = 4 )
	private Integer SOME2Cnt;
	@Schema ( description = "은행코드", example = "004", maxLength = 3 )
	private String stlBankCd;
	@Schema ( description = "입금예정일(yyyyMMdd)", example = "20260107", maxLength = 8 )
	private String SOME3Date;
	@Schema ( description = "부가세 대리납부금액", example = "88880000", maxLength = 15 )
	private Long vatFeeAmt;
	@Schema ( description = "계좌번호(앞 5자리 외 마스킹 처리)", example = "12345******", maxLength = 20 )
	private String stlAcctNo;

}
