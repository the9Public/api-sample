package the9a.sample.api_sample.batch.mapper;

import java.util.List;
import java.util.Set;

import org.apache.ibatis.annotations.Param;

import the9a.sample.api_sample.common.model.AkcUserInfoDTO;
import the9a.sample.api_sample.common.model.AkcUserInfoWithBizrNoDTO;

public interface AkcOrgDataLoadCommonMapperInterface {

	/**
	 * <pre>
	 *  마지막 BSS 테이블 적재 일자획득
	 * </pre>
	 * 
	 * @param loginId : 로그인 아이디
	 * @return : ID + 거래일자 yyyyMMdd
	 */
	List<AkcUserInfoDTO> getLstTrxDt(@Param("userIdList") Set<String> userIdList);

	/**
	 * <pre>
	 *	최종 기록 처리
	 * </pre>
	 * 
	 * @param userInfo : 등록대상 정보
	 */
	void updLstScpDt(AkcUserInfoWithBizrNoDTO userInfo);

}
