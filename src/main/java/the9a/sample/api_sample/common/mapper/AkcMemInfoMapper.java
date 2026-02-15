package the9a.sample.api_sample.common.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import the9a.sample.api_sample.model.commonItem.AkcMerInfoResponseItemDTO;


@Mapper
public interface AkcMemInfoMapper {

	void delBizrNoMemInfo(String bizrNo);

	void insMemInfo(
		@Param ( "item" ) AkcMerInfoResponseItemDTO item, // item
		@Param ( "regId" ) String regId, // regId
		@Param ( "regDt" ) String regDt // regDt
	);

	List<String> getMemNo(String bizrNo);

}
