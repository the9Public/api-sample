package the9a.sample.api_sample.common.component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import the9a.sample.api_sample.common.model.table.AkcOrgTotDTO;
import the9a.sample.api_sample.model.commonItem.AkcAuthDSumResponseItemDTO;

@Component
public class AkcOrgTotConverter {

	/**
	 * <pre>
	 *	일별 데이터를 일별 데이터로 정제처리
	 * </pre>
	 * 
	 * @param loginId : 로그인 아이디
	 * @param data    : List<AkcAuthDSumResponseItemDTO> ( 일별 준비된 데이터 )
	 * @return : List<AkcOrgTotDTO> 모두 합쳐 일별로 정제된 데이터
	 */
	public List<AkcOrgTotDTO> convert(String loginId, List<AkcAuthDSumResponseItemDTO> data) {

		Map<String, AkcOrgTotDTO> summaryMap = new LinkedHashMap<String, AkcOrgTotDTO>();

		for (AkcAuthDSumResponseItemDTO item : data) {
			String key = item.getStdDate();

			AkcOrgTotDTO target = summaryMap.get(key);

			if (target == null) {
				target = new AkcOrgTotDTO();
				target.from(loginId, item);

				summaryMap.put(key, target);
			} else {
				target.setTrxAmt(target.getTrxAmt() + item.getTrnsAmt());
				target.setTrxCnt(target.getTrxCnt() + item.getTrnsCnt());

				target.setAprvAmt(target.getAprvAmt() + item.getAuthAmt());
				target.setAprvCnt(target.getAprvCnt() + item.getAuthCnt());

				target.setCnclAmt(target.getCnclAmt() + item.getCnclAmt());
				target.setCnclCnt(target.getCnclCnt() + item.getCnclCnt());
			}

		}

		return new ArrayList<AkcOrgTotDTO>(summaryMap.values());

	}

}
