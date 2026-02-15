package the9a.sample.api_sample.v1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.model.AkcDefaultApiRequestDTO;
import the9a.sample.api_sample.common.model.AkcFrToApiRequestDTO;
import the9a.sample.api_sample.common.model.DataResponseDTO;
import the9a.sample.api_sample.common.model.DefaultResponseDTO;

@Slf4j
@Tag(name = "API 처리", description = "")
@RestController
@RequestMapping(value = "api-sample/v1")
@UseCompressResponse
public class AkcV1Controller {

	@Autowired
	AkcV1AgreeService agreeService;
	@Autowired
	AkcV1DataAuthService dataAuthService;
	@Autowired
	AkcV1DataSOME2Service dataSOME2Service;
	@Autowired
	AkcV1DataSOME3Service dataSOME3Service;
	@Autowired
	AkcV1DataMerinfoService dataMerinfoService;
	private final static EnumReqOption defaultOption = EnumReqOption.MANUAL;

	@Operation(summary = "동의처리", description = "회원 동의 처리", tags = { "회원동의" })
	@PostMapping("/agree")
	public DefaultResponseDTO agree(@RequestBody AkcDefaultApiRequestDTO request) {

		return agreeService.agree(request, defaultOption);

	}

	@Operation(summary = "동의철회", description = "회원 동의 철회", tags = { "회원동의" })
	@PostMapping("/disagree")
	public DefaultResponseDTO disagree(@RequestBody AkcDefaultApiRequestDTO request) {

		return agreeService.disagree(request, defaultOption);

	}

	@Operation(summary = "건별승인내역조회", description = "승인내역 조회 (건별)", tags = { "승인내역", "건별" })
	@PostMapping("/auth")
	public DefaultResponseDTO auth(@RequestBody AkcFrToApiRequestDTO request) {

		return dataAuthService.auth(request, defaultOption);

	}

	@Operation(summary = "일별승인내역조회", description = "승인내역 조회 (일별)", tags = { "승인내역", "일별" })
	@PostMapping("/authd")
	public DefaultResponseDTO authd(@RequestBody AkcFrToApiRequestDTO request) {

		return dataAuthService.authDSum(request, defaultOption);

	}

	@Operation(summary = "건별SOME2조회", description = "SOME2 조회 (건별)", tags = { "SOME2", "건별" })
	@PostMapping("/SOME2")
	public DefaultResponseDTO SOME2(@RequestBody AkcFrToApiRequestDTO request) {

		return dataSOME2Service.SOME2(request, defaultOption);

	}

	@Operation(summary = "건별입금예정내역조회", description = "입금예정내역 조회 (건별)", tags = { "입금예정내역", "건별" })
	@PostMapping("/SOME3")
	public DefaultResponseDTO SOME3(@RequestBody AkcFrToApiRequestDTO request) {

		return dataSOME3Service.SOME3(request, defaultOption);

	}

	@Operation(summary = "가맹점정보조회", description = "가맹점계약정보조회", tags = { "가맹점 정보" })
	@PostMapping("/merinfo")
	public DataResponseDTO merinfo(
			@Parameter(description = "응답값 압축여부 N:미사용, 그외는 사용", required = false) @RequestBody AkcDefaultApiRequestDTO request) {

		return dataMerinfoService.merinfo(request, defaultOption);

	}

}
