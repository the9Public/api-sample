package the9a.sample.api_sample.v1.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import the9UtilPack.JsonMapperUtil;
import the9a.sample.api_sample.common.constant.EnumReqOption;
import the9a.sample.api_sample.common.model.AkcDefaultApiRequestDTO;
import the9a.sample.api_sample.common.model.DataResponseDTO;
import the9a.sample.api_sample.model.commonItem.AkcMerInfoResponseItemDTO;
import the9a.sample.api_sample.v1.model.AkcCommonResponseDTO;

@Slf4j
@Service
public class AkcV1DataMerinfoService {

	@Autowired
	AksV1ORGConnector ORGConn;
	@Autowired
	AkcV1AgreeService agreeService;

	/**
	 * <pre>
	 *	건별 SOME2 처리
	 * </pre>
	 * 
	 * @param data      : 요청데이터
	 * @param reqOption : 요청유형
	 * @return
	 */
	public DataResponseDTO merinfo(AkcDefaultApiRequestDTO data, EnumReqOption reqOption) {

		String bizrNo = data.getBizrNo();
		String loginId = agreeService.validAgreeAndGetLoginId(data, reqOption);
		AkcCommonResponseDTO<AkcMerInfoResponseItemDTO> item = ORGConn.merinfo(loginId, reqOption, bizrNo);
		String resString = JsonMapperUtil.toJsonStringFailNull(item);

		return DataResponseDTO.builder().errCode("0000").errMsg("조회가 완료되었습니다.").data(resString).build();

	}

}
