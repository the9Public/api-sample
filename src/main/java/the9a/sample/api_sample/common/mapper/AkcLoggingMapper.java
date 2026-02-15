package the9a.sample.api_sample.common.mapper;

import org.apache.ibatis.annotations.Mapper;

import the9a.sample.api_sample.common.model.AkcLogging.AkcLoggingDataDTO;
import the9a.sample.api_sample.common.model.AkcLogging.AkcLoggingReqDTO;
import the9a.sample.api_sample.common.model.AkcLogging.AkcLoggingResDTO;


@Mapper
public interface AkcLoggingMapper {

	Long getJobNo();

	void insertReqHist(AkcLoggingReqDTO data);

	void insertDataHist(AkcLoggingDataDTO data);

	void updReqData(AkcLoggingDataDTO data);

	void updConExcptData(AkcLoggingDataDTO data);

	void updResData(AkcLoggingDataDTO data);

	void insertResHist(AkcLoggingResDTO data);

}
