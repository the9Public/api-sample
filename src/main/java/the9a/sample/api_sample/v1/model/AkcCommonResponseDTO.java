package the9a.sample.api_sample.v1.model;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import the9a.sample.api_sample.model.commonItem.AkcCommonItemInterface;

@Schema(description = "ORG  일별 조회 반환값")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AkcCommonResponseDTO<T extends AkcCommonItemInterface> {

	@Schema(description = "날짜 및 시각(yyyy-MM-ddThh24:mi:ss.mmm)", example = "", maxLength = 25)
	private String timestamp;
	@Schema(description = "HTTP 상태 코드", example = "200", maxLength = 3)
	private Integer status;
	@Schema(description = "총 페이지 수", example = "10")
	private Integer totalPage;
	@Schema(description = "총 데이터 수", example = "100")
	private Integer totalData;
	@Schema(description = "현재 페이지", example = "1")
	private Integer pageNum;
	@Schema(description = "현재 페이지의 데이터 수", example = "10")
	private Integer itemsSize;
	@Schema(description = "요청 페이지 경로", example = "/asdasd/asd")
	private String path;

	private List<T> items;

}
