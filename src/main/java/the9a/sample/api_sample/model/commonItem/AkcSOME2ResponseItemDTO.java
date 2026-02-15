package the9a.sample.api_sample.model.commonItem;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import the9a.sample.api_sample.util.jsonDeserialize.StringTrimDeserializer;


@Schema ( description = "ORG SOME2조회 상세 반환값" )
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AkcSOME2ResponseItemDTO implements AkcCommonItemInterface {

	@Schema ( description = "사업자번호", example = "1236512345", maxLength = 10 )
	private String buzNo;
	@Schema ( description = "카드사 코드", example = "01", maxLength = 2 )
	private String cardCo;
	@Schema ( description = "제휴카드사 코드", example = "01", maxLength = 2 )
	private String affiCardCo;
	@Schema ( description = "가맹점번호", example = "123651234511", maxLength = 12 )
	@JsonDeserialize ( using = StringTrimDeserializer.class )
	private String merNo;
	@Schema ( description = "승인번호", example = "a123158561", maxLength = 8 )
	private String authNo;
	@Schema ( description = "카드구분 (개인:0, 법인:1, 기타:2)", example = "1", maxLength = 2 )
	private String cardGubun;
	@Schema ( description = "카드종류 (신용:1, 체크:2, 직불:3, 해외:4, 구매전용:5, 선불/기프트:6, 기타:9)", example = "1", maxLength = 2 )
	private String cardClss;
	@Schema ( description = "총 매출금액", example = "88880000", maxLength = 15 )
	private Long SOME2Amt;
	@Schema ( description = "봉사료", example = "88880000", maxLength = 15 )
	private Long svcFee;
	@Schema ( description = "가맹점 수수료(기본수수료)", example = "88880000", maxLength = 15 )
	private Long basicFee;
	@Schema ( description = "포인트 수수료", example = "88880000", maxLength = 15 )
	private Long pointFee;
	@Schema ( description = "기타 수수료", example = "88880000", maxLength = 15 )
	private Long etcFee;
	@Schema ( description = "수수료 합계", example = "88880000", maxLength = 15 )
	private Long fee;
	@Schema ( description = "지급금액", example = "88880000", maxLength = 15 )
	private Long SOME3Amt;
	@Schema ( description = "거래일자(yyyyMMdd)", example = "20260101", maxLength = 8 )
	private String trnsDate;
	@Schema ( description = "매입일자(yyyyMMdd)", example = "20260102", maxLength = 8 )
	private String SOME2Date;
	@Schema ( description = "지급예정일자(yyyyMMdd)", example = "20260108", maxLength = 8 )
	private String SOME3ScdDate;
	@Schema ( description = "부가세 대리납부금액", example = "1111110", maxLength = 15 )
	private Long vatFee;

}
