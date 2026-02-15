package the9a.sample.api_sample.common.mapper;

import org.apache.ibatis.annotations.Mapper;

import the9a.sample.api_sample.common.model.table.AkcActOrgSome3DTO;

@Mapper
public interface AkcDataSOME3Mapper {

	/**
	 * <pre>
	 *	Some3 INSERT
	 * </pre>
	 * 
	 * @param data
	 */
	void insOrgSome3(AkcActOrgSome3DTO data);

}
