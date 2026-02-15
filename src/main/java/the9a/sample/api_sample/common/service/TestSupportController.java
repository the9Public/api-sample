package the9a.sample.api_sample.common.service;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;

import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@Profile({ "local", "default", "test" })
@Slf4j
@Tag(name = "테스트 지원모델", description = "")
@RequestMapping(value = "testSupport")
public class TestSupportController {

	@Operation(summary = "동의처리", description = "회원 동의 처리")
	@PostMapping("/authencrypt")
	public String getAuthEncrpyt(
			@Parameter(name = "loginId", description = "로그인 아이디", required = true, example = "dwahn95") @RequestParam("loginId") String loginId,

			@Parameter(name = "pswd", description = "단반향 비밀번호", required = true, example = "UTLnpBTzPSLv2eFyad9oyvEA2JBgc4DcwHzcFe0/8BY=") @RequestParam("pswd") String pswd)
			throws InvalidKeyException, UnsupportedEncodingException, NoSuchAlgorithmException, NoSuchProviderException,
			InvalidParameterSpecException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException,
			BadPaddingException, InvalidAlgorithmParameterException {

		return OpenApiEnc.authEncrypt(loginId, pswd, 1000 * 60 * 60 * 24 * 365);

	}

}
