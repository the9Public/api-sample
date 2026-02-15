package the9a.sample.api_sample.common.component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.common.mapper.CodeCacherMapper;
import the9a.sample.api_sample.common.model.AkcOrgCodeMapDTO;


@Component
@Slf4j
public class CodeCacher {

	private Map<String, AkcOrgCodeMapDTO> OrgBaseData = new HashMap<String, AkcOrgCodeMapDTO>();
	private Map<String, AkcOrgCodeMapDTO> finOrgCdData = new HashMap<String, AkcOrgCodeMapDTO>();
	private Map<String, AkcOrgCodeMapDTO> OrgBaseFinCdData = new HashMap<String, AkcOrgCodeMapDTO>();
	private Map<String, AkcOrgCodeMapDTO> finOrgCdFinCdData = new HashMap<String, AkcOrgCodeMapDTO>();
	@Autowired
	CodeCacherMapper sqlMapper;

	@PostConstruct
	public void init() {

		List<AkcOrgCodeMapDTO> codeList = sqlMapper.OrgCodeCaching();
		//,_ ==> ,replacement
		this.OrgBaseData = codeList.stream().collect(Collectors.toMap(AkcOrgCodeMapDTO::getOrgCd, item -> item, (existing, _) -> existing));
		log.info("CACHE OrgBaseData READY !!");
		this.finOrgCdData = codeList.stream().collect(Collectors.toMap(AkcOrgCodeMapDTO::getFinOrgCd, item -> item, (existing, _) -> existing));
		log.info("CACHE finOrgCdData READY !!");

		List<AkcOrgCodeMapDTO> finCodeList = sqlMapper.OrgFinCodeCaching();
		//,_ ==> ,replacement
		this.OrgBaseFinCdData = finCodeList.stream().collect(Collectors.toMap(AkcOrgCodeMapDTO::getOrgCd, item -> item, (existing, _) -> existing));
		log.info("CACHE OrgBaseFinCdData READY !!");
		this.finOrgCdFinCdData = finCodeList.stream().collect(Collectors.toMap(AkcOrgCodeMapDTO::getFinOrgCd, item -> item, (existing, _) -> existing));
		log.info("CACHE finOrgCdFinCdData READY !!");

	}

	/**
	 * <pre>
	 *	코드를 이용해 CodeMap 획득
	 * </pre>
	 * 
	 * @param  OrgCd : 코드
	 * @return
	 */
	public AkcOrgCodeMapDTO getCodeMapByOrgCd(String OrgCd) {

		return OrgBaseData.get(OrgCd);

	}

	/**
	 * <pre>
	 *	FinOrgCd를 이용해 CodeMap 획득
	 * </pre>
	 * 
	 * @param  finOrgCd : 금융기관코드
	 * @return
	 */
	public AkcOrgCodeMapDTO getCodeMapByFinOrgCd(String finOrgCd) {

		return finOrgCdData.get(finOrgCd);

	}

	/**
	 * <pre>
	 *	코드를 이용해 금융 CodeMap 획득
	 * </pre>
	 * 
	 * @param  OrgCd :  금융기관 코드
	 * @return
	 */
	public AkcOrgCodeMapDTO getFinCodeMapByOrgCd(String OrgFinCd) {

		return OrgBaseFinCdData.get(OrgFinCd);

	}

	/**
	 * <pre>
	 *	FinOrgCd를 이용해 금융 CodeMap 획득
	 * </pre>
	 * 
	 * @param  finOrgCd : 금융기관코드
	 * @return
	 */
	public AkcOrgCodeMapDTO getFinCodeMapByFinOrgCd(String finOrgCd) {

		return finOrgCdFinCdData.get(finOrgCd);

	}

}
