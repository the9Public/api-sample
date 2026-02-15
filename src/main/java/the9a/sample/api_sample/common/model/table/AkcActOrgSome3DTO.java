package the9a.sample.api_sample.common.model.table;

import java.util.Optional;

import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import the9a.sample.api_sample.common.model.AkcOrgCodeMapDTO;
import the9a.sample.api_sample.model.commonItem.AkcSOME3ResponseItemDTO;

@Schema(description = "Some3데이터처리")
@Alias("AkcActOrgSome3DTO")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AkcActOrgSome3DTO {

	@Schema(description = "로그인 아이디", example = "3464634", maxLength = 20)
	private String loginId;
	@Schema(description = "입금일", example = "20251230", maxLength = 8)
	private String payDt;
	@Schema(description = "금융기관코드 : LC", example = "111", maxLength = 3)
	private String cardOrgCd;
	@Schema(description = "금융기관명 : LC", example = "***카드", maxLength = 40)
	private String cardOrgNm;
	@Schema(description = "가맹점번호", example = "11045045040", maxLength = 15)
	private String memGrpId;
	@Schema(description = "금융기관코드 : LFC", example = "111", maxLength = 3)
	private String bankOrgCd;
	@Schema(description = "금융기관명 :  LFC", example = "222222", maxLength = 40)
	private String bankOrgNm;
	@Schema(description = "계좌번호", example = "11111*********", maxLength = 20)
	private String acntNo;
	@Schema(description = "매출건수", example = "1800")
	private Integer salesCnt;
	@Schema(description = "매출금액", example = "88880000")
	private Long salesAmt;
	@Schema(description = "보류중금액", example = "88880000")
	private Long deferAmt;
	@Schema(description = "부가세", example = "88880000")
	private Long vat;
	@Schema(description = "기타", example = "88880000")
	private Long etcAmt;
	@Schema(description = "실입금액", example = "88880000")
	private Long finalAmt;

	/**
	 * <pre>
	 *	데이터 fullfill
	 * </pre>
	 * 
	 * @param loginId  : 로그인 아이디
	 * @param cardCode : cardCo 를 이용해 획득한값
	 * @param bankCode : stlBankCd 를 이용해 획득한값
	 * @param item     : 데이터셋
	 * @return : 객체 자체
	 */
	public AkcActOrgSome3DTO from(String loginId, AkcOrgCodeMapDTO cardCode, AkcOrgCodeMapDTO bankCode,
			AkcSOME3ResponseItemDTO item) {

		this.loginId = loginId;
		this.payDt = item.getSOME3Date();
		this.cardOrgCd = cardCode.getFinOrgCd();
		this.cardOrgNm = cardCode.getCodeNm();
		this.memGrpId = item.getMerNo();
		this.bankOrgCd = bankCode.getFinOrgCd();
		this.bankOrgNm = bankCode.getCodeNm();
		this.acntNo = item.getStlAcctNo();
		this.salesCnt = item.getSOME2Cnt();
		this.salesAmt = item.getSOME2Amt();
		this.deferAmt = item.getRsvAmt();
		this.vat = item.getVatFeeAmt();
		this.etcAmt = Optional.ofNullable(item.getRsvRlsAmt()).orElse(0L)
				+ Optional.ofNullable(item.getReRcpAmt()).orElse(0L);
		this.finalAmt = item.getRcpScdAmt();

		return this;

	}

}
