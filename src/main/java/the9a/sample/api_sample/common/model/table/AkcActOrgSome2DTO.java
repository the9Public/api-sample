package the9a.sample.api_sample.common.model.table;

import java.util.Arrays;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import the9UtilPack.CommonLibrary;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.model.commonItem.AkcSOME2ResponseItemDTO;

@Schema(description = "Some2 데이터처리")
@Alias("AkcActOrgSome2DTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AkcActOrgSome2DTO {

	@Schema(description = "작업일", example = "20260302", maxLength = 8)
	private String jobDt;
	@Schema(description = "로그인 아이디", example = "123412124", maxLength = 20)
	private String loginId;
	@Schema(description = "금융기관코드 : LC", example = "111", maxLength = 3)
	private String finOrgCd;
	@Schema(description = "카드유형 (0:체크,1:신용)", example = "0", maxLength = 1)
	private String cardType;
	@Schema(description = "거래일", example = "20251230", maxLength = 8)
	private String trdDt;
	@Schema(description = "승인번호", example = "23209395", maxLength = 20)
	private String aprvNo;
	@Schema(description = "매입일", example = "20251231", maxLength = 8)
	private String purchDt;
	@Schema(description = "입금예정일", example = "20251231", maxLength = 8)
	private String rsrvDt;
	@Schema(description = "취소여부", example = "Y", maxLength = 1)
	private String cancelYn;
	@Schema(description = "거래금액", example = "11500", maxLength = 12)
	private Long trdAmt;
	@Schema(description = "입금예정액", example = "11495", maxLength = 12)
	private Long rsrvAmt;
	@Schema(description = "수수료", example = "5", maxLength = 10)
	private Long fee;
	@Schema(description = "가맹점수수료", example = "5", maxLength = 10)
	private Long frFee;
	@Schema(description = "포인트수수료", example = "0", maxLength = 10)
	private Long pntFee;
	@Schema(description = "기타수수료", example = "0", maxLength = 10)
	private Long etcFee;
	@Schema(description = "소스 기관", example = "ORG", maxLength = 10)
	private String srcOrg;
	@Schema(description = "가맹점번호", example = "123651234511", maxLength = 20)
	private String memGrpId;

	/**
	 * <pre>
	 *	기본 날짜 정보 셋업
	 * </pre>
	 *
	 */
	private void defaultDateSetup() {

		String dt14 = CommonLibrary.dateToString(new Date(), "yyyyMMddHHmmss");
		this.jobDt = StringUtils.left(dt14, 8);

	}

	/**
	 * <pre>
	 *	데이터 fullfill
	 * </pre>
	 * 
	 * @param loginId  : 로그인 아이디
	 * @param finOrgCd : cardCo 를 finOrgCd 치환한 값
	 * @param item     : 데이터셋
	 * @return : 객체 자체
	 */
	public AkcActOrgSome2DTO from(String loginId, String finOrgCd, AkcSOME2ResponseItemDTO item) {

		defaultDateSetup();
		this.loginId = loginId;
		this.finOrgCd = finOrgCd;
		this.cardType = (Arrays.asList(new String[] { "1", // 신용
				"4" // 해외
		}).contains(item.getCardClss())) ? "1" : "0";
		this.trdDt = item.getTrnsDate();
		this.aprvNo = item.getAuthNo();
		this.purchDt = item.getSOME2Date();
		this.rsrvDt = item.getSOME3ScdDate();
		this.cancelYn = "N";
		this.trdAmt = item.getSOME2Amt();
		this.rsrvAmt = item.getSOME3Amt();
		this.fee = item.getFee();
		this.frFee = item.getBasicFee();
		this.pntFee = item.getPointFee();
		this.etcFee = item.getPointFee();
		this.memGrpId = item.getMerNo();
		this.srcOrg = Constants.SRC_ORG;

		return this;

	}

}
