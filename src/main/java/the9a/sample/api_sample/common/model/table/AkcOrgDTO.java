package the9a.sample.api_sample.common.model.table;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.extern.slf4j.Slf4j;
import the9UtilPack.CommonLibrary;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.model.commonItem.AkcAuthResponseItemDTO;

@Schema(description = "Org 데이터처리")
@Alias("AkcOrgDTO")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Slf4j
public class AkcOrgDTO {

	@Schema(description = "작업일", example = "20260302", maxLength = 8)
	private String jobDt;
	@Schema(description = "로그인 아이디", example = "1111", maxLength = 20)
	private String loginId;
	@Schema(description = "금융기관코드 : LC", example = "211", maxLength = 3)
	private String finOrgCd;
	@Schema(description = "거래일", example = "20251230", maxLength = 8)
	private String trxDt;
	@Schema(description = "거래시간", example = "1611", maxLength = 4)
	private String trxTm;
	@Schema(description = "승인번호", example = "23209395", maxLength = 20)
	private String aprvNo;
	@Schema(description = "거래유형 O:일시, A:할부", example = "O", maxLength = 1)
	private String trxType;
	@Schema(description = "거래금액", example = "11500", maxLength = 12)
	private Long trxAmt;
	@Schema(description = "취소여부", example = "Y", maxLength = 1)
	private String cancelYn;
	@Schema(description = "할부월수", example = "6", maxLength = 3)
	private Integer alotMonthsCnt;
	@Schema(description = "기록시간", example = "20260302214209", maxLength = 14)
	private String recordDtm;
	@Schema(description = "소스 기관", example = "ORG", maxLength = 10)
	private String srcOrg;
	@Schema(description = "가맹점번호", example = "123651234511", maxLength = 20)
	private String memGrpId;

	public void setTrxTm(String trxTm) {

		this.trxTm = (trxTm == null ? "" : StringUtils.left(trxTm, 4));

	}

	/**
	 * <pre>
	 *	기본 날짜 정보 셋업
	 * </pre>
	 *
	 */
	private void defaultDateSetup() {

		String dt14 = CommonLibrary.dateToString(new Date(), "yyyyMMddHHmmss");
		this.jobDt = StringUtils.left(dt14, 8);
		this.recordDtm = dt14;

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
	public AkcOrgDTO from(String loginId, String finOrgCd, AkcAuthResponseItemDTO item) {

		defaultDateSetup();
		this.loginId = loginId;
		this.finOrgCd = finOrgCd;
		this.trxDt = item.getTrnsDate();
		setTrxTm(item.getTrnsTime());
		this.aprvNo = item.getAuthNo();
		this.trxAmt = item.getAuthAmt();
		this.cancelYn = "N";
		this.alotMonthsCnt = NumberUtils.toInt(item.getInsTrm(), 0);
		this.trxType = alotMonthsCnt == 0 ? "O" : "A";
		this.memGrpId = item.getMerNo();
		this.srcOrg = Constants.SRC_ORG;

		return this;

	}

}
