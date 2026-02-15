package the9a.sample.api_sample.common.mapper;

import org.apache.ibatis.annotations.Mapper;

import the9a.sample.api_sample.common.model.table.AkcOrgDTO;
import the9a.sample.api_sample.common.model.table.AkcOrgTotDTO;

@Mapper
public interface AkcDataAuthMapper {

	/**
	 * <pre>
	 * INSERT
	 * </pre>
	 * 
	 * @param data
	 */
	void insOrgBkdn(AkcOrgDTO data);

	/**
	 * <pre>
	 * TOT INSERT
	 * </pre>
	 * 
	 * @param data
	 */
	void insOrgTotBkdn(AkcOrgTotDTO data);

}
