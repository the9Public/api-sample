package the9a.sample.api_sample.batch.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import the9a.sample.api_sample.batch.model.AkcBatchTargetDTO;


@Mapper
public interface AkcBatchMapper {

	/**
	 * <pre>
	 * 배치대상획득
	 * </pre>
	 * 
	 * @return : 배치대상자
	 */
	List<AkcBatchTargetDTO> getTarget();

	/**
	 * <pre>
	 * 	가까운 업무일 획득
	 * </pre>
	 * 
	 * @param  targetDate : 대상일자
	 * @return            : 일자
	 */
	String getNearWorkDay(String targetDate);

}
