package the9a.sample.api_sample.common.service;

import java.util.List;

import the9a.sample.api_sample.common.model.AkcFrToApiRequestDTO;
import the9a.sample.api_sample.common.model.AkcUserInfoDTO;


public interface AkcBatchExecutorInterface {

	/**
	 * <pre>
	 *	배치 실행처리
	 * </pre>
	 * 
	 * @param  item         : 수집에 관련된 데이터
	 * @param  userInfoList : 해당 사업자 번호에 귀속된 유저의 정보
	 * @return              : 배치 처리건 유무 True: 처리됨, false : 처리할건 없음
	 */
	public boolean batchExecute(AkcFrToApiRequestDTO item, List<AkcUserInfoDTO> userInfoList);

}
