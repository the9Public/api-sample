package the9a.sample.api_sample.batch;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import the9a.sample.api_sample.common.model.DefaultResponseDTO;

@RestController
@Tag(name = "배치 수동실행", description = "")
@RequestMapping(value = "api-sample/batch")
@ConditionalOnProperty(prefix = "service.akc", name = "is-batch-master", havingValue = "Y")
public class BatchController {

	@Autowired
	private BatchService service;

	@Operation(summary = "수집", description = "수집처리", tags = { "수집" })
	@PostMapping("/OrgBatch")
	public DefaultResponseDTO OrgBatch() {

		DefaultResponseDTO response = DefaultResponseDTO.builder().errCode("0000").errMsg("배치가 수행되었습니다.").build();

		if (!service.OrgDataLoadBatch()) {
			response.setErrCode("E999");
			response.setErrMsg("배치가 이미 수행중이므로 수행할수 없었습니다.");
		}

		return response;

	}

}
