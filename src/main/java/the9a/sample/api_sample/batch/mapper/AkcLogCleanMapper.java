package the9a.sample.api_sample.batch.mapper;

import org.apache.ibatis.annotations.Mapper;


@Mapper
public interface AkcLogCleanMapper {

	/**
	 * <pre>
	 * 요청기록 삭제
	 * </pre>
	 * 
	 * @return : 삭제 기준일
	 */
	void delReqHist(String targetDate);

	/**
	 * <pre>
	 * 응답기록 삭제
	 * </pre>
	 * 
	 * @return : 삭제 기준일
	 */
	void delResHist(String targetDate);

	/**
	 * <pre>
	 * 기록 데이터 삭제
	 * </pre>
	 * 
	 * @return : 삭제 기준일
	 */
	void delDataHist(String targetDate);

}
