package the9a.sample.api_sample.common.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import the9a.sample.api_sample.common.model.AkcOrgCodeMapDTO;


@Mapper
public interface CodeCacherMapper {

	/**
	 * <pre>
	 *	코드 캐싱
	 * </pre>
	 * 
	 * @return
	 */
	List<AkcOrgCodeMapDTO> OrgCodeCaching();

	/**
	 * <pre>
	 * 금융기관코드캐싱
	 * </pre>
	 * 
	 * @return
	 */
	List<AkcOrgCodeMapDTO> OrgFinCodeCaching();

}
