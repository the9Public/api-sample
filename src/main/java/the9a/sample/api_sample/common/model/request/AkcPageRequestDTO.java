package the9a.sample.api_sample.common.model.request;

import org.apache.ibatis.type.Alias;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;


@Schema ( description = "akc 페이징 요청모델" )
@Alias ( "AkcPageRequestDTO" )
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode ( callSuper = true )
@SuperBuilder
public class AkcPageRequestDTO extends AkcDefaultRequestDTO // implements AkcDefaultRequestInterface 
{

	@Schema ( description = "요청할 페이지 번호(초기는 1)", example = "1" )
	private Integer pageNum;

}
