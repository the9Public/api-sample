package the9a.sample.api_sample.common.model;

import java.text.ParseException;

import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.type.Alias;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import the9UtilPack.CommonLibrary;
import the9a.sample.api_sample.v1.model.AkcAgreeResponseDTO;
import the9a.sample.api_sample.v1.model.AkcDisagreeResponseDTO;

@Schema(description = "동의 취합")
@Alias("AkcDataMergeAgreeDTO")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcDataMergeAgreeDTO {

	@Schema(description = "사업자번호", example = "1231254321", maxLength = 10)
	private String mbsrId;
	@Schema(description = "이용기관 로그인 아이디", example = "", maxLength = 22)
	private String agcyId;
	@Schema(description = "유효기간 시작일(yyyyMMdd)", example = "", maxLength = 8)
	private String strtDate;
	@Schema(description = "유효기간 마지막일(yyyyMMdd)", example = "", maxLength = 8)
	private String endDate;
	@Schema(description = "동의철회일자", example = "", maxLength = 8)
	private String disagreeDate;
	@Schema(description = "로그인 아이디", example = "", maxLength = 30)
	private String loginId;

	/**
	 * <pre>
	 *	동의 결과로 부터 데이터 생성
	 * </pre>
	 * 
	 * @param data
	 * @param loginId
	 */
	public AkcDataMergeAgreeDTO from(AkcAgreeResponseDTO data, String loginId) {

		this.mbsrId = data.getMbsrId(); // 사업자번호
		this.agcyId = data.getAgcyId(); // 이용기관 로그인 아이디
		this.strtDate = data.getStrtDate(); // 유효기간 시작일
		this.endDate = data.getEndDate(); // 유효기간 마지막일
		this.disagreeDate = null;
		this.loginId = loginId;

		return this;

	}

	/**
	 * <pre>
	 *	동의 철회 결과로 부터 데이터 생성
	 * </pre>
	 * 
	 * @param data
	 * @param loginId
	 * @throws ParseException
	 */
	public AkcDataMergeAgreeDTO from(AkcDisagreeResponseDTO data, String loginId) throws ParseException {

		this.mbsrId = data.getMbsrId(); // 사업자번호
		this.agcyId = data.getAgcyId(); // 이용기관 로그인 아이디

		String disagreeDateString = data.getDisagreeDate();

		if (StringUtils.isNotBlank(disagreeDateString)) {
			this.disagreeDate = CommonLibrary.dateToString(
					CommonLibrary.stringToDate(disagreeDateString, "yyyy-MM-dd'T'HH:mm:ss.SSS"), "yyyyMMdd");
		}

		this.loginId = loginId;

		return this;

	}

}
