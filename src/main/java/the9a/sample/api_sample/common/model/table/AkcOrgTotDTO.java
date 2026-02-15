package the9a.sample.api_sample.common.model.table;

import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import the9UtilPack.CommonLibrary;
import the9a.sample.api_sample.common.constant.Constants;
import the9a.sample.api_sample.model.commonItem.AkcAuthDSumResponseItemDTO;

@Schema(description = "Tot 데이터처리")
@Alias("AkcOrgTotDTO")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AkcOrgTotDTO {

	@Schema(description = "작업일", example = "20260302", maxLength = 8)
	private String jobDt;
	@Schema(description = "로그인 아이디", example = "11111", maxLength = 20)
	private String loginId;
	@Schema(description = "거래일", example = "20251230", maxLength = 8)
	private String trxDt;
	@Schema(description = "거래금액", example = "10500", maxLength = 12)
	private Long trxAmt;
	@Schema(description = "거래건수", example = "11", maxLength = 6)
	private Integer trxCnt;
	@Schema(description = "승인금액", example = "11500", maxLength = 12)
	private Long aprvAmt;
	@Schema(description = "승인건수", example = "10", maxLength = 6)
	private Integer aprvCnt;
	@Schema(description = "취소금액", example = "1000", maxLength = 12)
	private Long cnclAmt;
	@Schema(description = "취소건수", example = "1", maxLength = 6)
	private Integer cnclCnt;
	@Schema(description = "기록시간", example = "20260302214209", maxLength = 14)
	private String recordDtm;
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
	public AkcOrgTotDTO from(String loginId, AkcAuthDSumResponseItemDTO item) {

		defaultDateSetup();
		this.loginId = loginId;
		this.trxDt = item.getStdDate();
		this.trxAmt = item.getTrnsAmt();
		this.trxCnt = item.getTrnsCnt();
		this.aprvAmt = item.getAuthAmt();
		this.aprvCnt = item.getAuthCnt();
		this.cnclAmt = item.getCnclAmt();
		this.cnclCnt = item.getCnclCnt();
		this.srcOrg = Constants.SRC_ORG;
		this.memGrpId = item.getMerNo();

		return this;

	}

}
