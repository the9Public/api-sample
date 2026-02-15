package the9a.sample.api_sample.model.commonItem;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "ORG 정보조회 상세 반환값")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AkcMerInfoResponseItemDTO implements AkcCommonItemInterface {

	@Schema(description = "사업자번호", example = "1236512345", maxLength = 10)
	private String buzNo;
	@Schema(description = "카드사 코드", example = "01", maxLength = 2)
	private String cardCo;
	@Schema(description = "가맹점명", example = "1111055", maxLength = 40)
	private String merNm;
	@Schema(description = "가맹점번호", example = "123651234511", maxLength = 12)
	private String merNo;
	@Schema(description = "대표자성명", example = "대표자", maxLength = 20)
	private String rsvNm;
	@Schema(description = "우편번호", example = "01123", maxLength = 6)
	private String zipCd;
	// 150 Byte 이나 AES256 + BASE64 처리결과의 크기를 허용
	@Schema(description = "주소", example = "가나다동 112233", maxLength = 224)
	private String addr;
	@Schema(description = "자체업종코드", example = "112200", maxLength = 6)
	private String merTypeCard;
	@Schema(description = "수수료율(신용)", example = "0.21", maxLength = 5)
	private String singyongFeeRate;
	@Schema(description = "수수료율(체크-전문계)", example = "0.21", maxLength = 5)
	private String checkFeeRateC;
	@Schema(description = "수수료율(체크-은행계)", example = "0.21", maxLength = 5)
	private String checkFeeRateB;
	@Schema(description = "대금지급주기", example = "01", maxLength = 2)
	private String SOME3Period;
	@Schema(description = "결제계좌 은행 코드", example = "001", maxLength = 3)
	private String stlBankCd;
	@Schema(description = "계약일(yyyyMMdd)", example = "20200101", maxLength = 8)
	private String contDate;
	@Schema(description = "해지일(yyyyMMdd)", example = "20250101", maxLength = 8)
	private String cnclDate;

}
