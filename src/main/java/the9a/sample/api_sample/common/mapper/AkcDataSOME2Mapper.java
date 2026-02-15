package the9a.sample.api_sample.common.mapper;

import org.apache.ibatis.annotations.Mapper;

import the9a.sample.api_sample.common.model.table.AkcActOrgSome2DTO;

@Mapper
public interface AkcDataSOME2Mapper {

	/**
	 * <pre>
	 *	Some2 INSERT
	 * </pre>
	 * 
	 * @param data
	 */
	void insOrgSome2(AkcActOrgSome2DTO data);

}
