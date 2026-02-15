package the9a.sample.api_sample.common.mapper;

import java.util.Set;

import org.apache.ibatis.annotations.Mapper;

import the9a.sample.api_sample.common.model.AkcDataMergeAgreeDTO;
import the9a.sample.api_sample.common.model.AkcUserInfoWithBizrNoDTO;


@Mapper
public interface AkcAgreeMapper {

	Integer validAgree(AkcUserInfoWithBizrNoDTO userInfo);

	Integer validDisagree(String bizrNo);

	void mergeAgree(AkcDataMergeAgreeDTO data);

	void insAgreeUser(AkcUserInfoWithBizrNoDTO data);

	void delAgreeUser(AkcUserInfoWithBizrNoDTO data);

	Integer getAgreeUserCnt(String bizrNo);

	Set<String> getAgreeUserList(String bizrNo);

}
