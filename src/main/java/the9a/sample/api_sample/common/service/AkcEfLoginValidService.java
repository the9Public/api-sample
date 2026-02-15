package the9a.sample.api_sample.common.service;

import java.util.HashMap;
import java.util.concurrent.TimeoutException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import the9a.sample.api_sample.common.exception.ErrorCodes;
import the9a.sample.api_sample.common.exception.ServiceException;
import the9a.sample.api_sample.common.mapper.EfloginValidMapper;
import the9a.sample.api_sample.common.model.AkcDefaultApiRequestDTO;

@Slf4j
@Service
public class AkcEfLoginValidService {

	@Autowired
	EfloginValidMapper efloginValidMapper;
	private String efPswd = "";
	private boolean activeEfPswd = false;
	@Value("${service.enforce.bypass.id.prefix:}")
	private String efIdPrefix;

	AkcEfLoginValidService(@Value("${service.enforce.bypass.password:}") String efPswd) {

		if (StringUtils.isNotBlank(efPswd) && efPswd.length() > 64) {
			String info = """

					Eflogin 인증시 강제 허용 비밀번호가 설정되었습니다.
					=======================================

					%s

					=======================================

					""";
			info = String.format(info, efPswd);

			log.debug(info);

			this.efPswd = efPswd;
			activeEfPswd = true;
		}

	}

	/**
	 * <pre>
	 *	기본 API 요청 DTO 를 통한 검증
	 * </pre>
	 * 
	 * @param requestDto : 기본 API 요청 DTO
	 * @return : 검증된 로그인 아이디
	 */
	public String validLogin(AkcDefaultApiRequestDTO requestDto) {

		return validLogin(requestDto.getEfLoginId(), requestDto.getBizrNo());

	}

	/**
	 * <pre>
	 *	efLoginId 검증
	 * </pre>
	 * 
	 * @param efLoginId : 요청 OpenApiEncAuth로 암호화된값
	 * @param bizrNo    : 사업자번호
	 * @return : 검증된 로그인 아이디
	 */
	public String validLogin(String efLoginId, String bizrNo) {

		if (StringUtils.isBlank(efLoginId)) {
			throw new ServiceException(ErrorCodes.VALID_EFLOGIN_ID_CANT_FOUND_PARAM, bizrNo);
		}

		// [0] : Id
		// [1] : Pw
		String[] loginParams = new String[] {};

		try {
			loginParams = OpenApiDec.authDecrypt(efLoginId);
		} catch (TimeoutException e) {
			throw new ServiceException(ErrorCodes.VALID_EFLOGIN_ID_TIME_LIMIT_OVER, bizrNo);
		}

		String loginId = loginParams[0], pwd = loginParams[1];

		if (activeEfPswd && efPswd.equals(pwd)) {
			int nDefaultSize = efIdPrefix.length();
			return efIdPrefix + StringUtils.right(loginId, 20 - nDefaultSize);
		}

		HashMap<String, String> paramMap = new HashMap<String, String>();

		try {
			paramMap.put("loginId", loginId);
			paramMap.put("pswd", pwd);
			paramMap.put("bizrNo", bizrNo);
		} catch (Exception e) {
			throw new ServiceException(ErrorCodes.VALID_EFLOGIN_ID_IS_WRONG_DATA, bizrNo);
		}

		Integer cnt = 0;

		try {
			cnt = efloginValidMapper.validIdPw(paramMap);
		} catch (Exception e) {
			log.error("validIdPw 실패", e);
			throw new ServiceException(ErrorCodes.VALID_EFLOGIN_ID_CHECK_FAILED, bizrNo);
		}

		if (cnt != 1) {
			throw new ServiceException(ErrorCodes.VALID_EFLOGIN_ID_IS_NOT_MEMBER, bizrNo);
		}

		return loginId;

	}

}
