package the9a.sample.api_sample.common.model;

import org.apache.ibatis.type.Alias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Schema ( description = " 코드 맵" )
@Alias ( "AkcOrgCodeMapDTO" )
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AkcOrgCodeMapDTO {

	@Schema ( description = "기관명", example = "신한카드", maxLength = 200 )
	private String codeNm;
	@Schema ( description = "finOrgCd", example = "218", maxLength = 3 )
	private String finOrgCd;
	@Schema ( description = "협회 코드", example = "03", maxLength = 2 )
	private String OrgCd;
	@Schema ( description = "사용여부", example = "Y", maxLength = 1 )
	private String useYn;

}
