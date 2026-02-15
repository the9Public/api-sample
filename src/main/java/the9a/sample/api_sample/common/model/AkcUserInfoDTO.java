package the9a.sample.api_sample.common.model;

import org.apache.ibatis.type.Alias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Schema ( description = "배치대상 사용자 정보" )
@Alias ( "AkcUserInfoDTO" )
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AkcUserInfoDTO {

	@Schema ( description = "로그인 아이디", example = "dddwww111", maxLength = 30 )
	private String loginId;
	@Schema ( description = "스크래핑 날짜", example = "20251231", maxLength = 8 )
	private String scrDt;

}
