package the9a.sample.api_sample.common.model;

import org.apache.ibatis.type.Alias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Schema ( description = "배치대상 사용자 정보" )
@Alias ( "AkcUserInfoWithBizrNoDTO" )
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode ( callSuper = true )
public class AkcUserInfoWithBizrNoDTO extends AkcUserInfoDTO {

	@Schema ( description = "사업자번호", example = "1112233333", maxLength = 10 )
	private String bizrNo;

}
