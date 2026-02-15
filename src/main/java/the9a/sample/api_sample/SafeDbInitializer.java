package the9a.sample.api_sample;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SafeDbInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

	@Override
	public void initialize(ConfigurableApplicationContext applicationContext) {

		ConfigurableEnvironment environment = applicationContext.getEnvironment();
		List<String> profileList = Arrays.asList(environment.getActiveProfiles());

		String localProfileName = "local";

		boolean isLocal = profileList.contains(localProfileName) || profileList.isEmpty();

		if (!isLocal) {
			String helpMsg = String.format("""
					//////////////


					만약 local 실행환경일 경우 Safedb 기동을 위해 프로필 값에 %s 을 넣어 주세요


					//////////////
					""", localProfileName);
			log.debug(helpMsg);
		}

		try {
			SafeCrypto.setConfig(isLocal);
			// ENC,DEC TEST
			String enc = SafeCrypto.encFI("a");
			log.debug("ENC : {}", enc);
			log.debug("DEC : {}", SafeCrypto.decFI(enc));
		} catch (IOException e) {
			log.error("SafeCrypto(Safedb) Initialize failed..", e);
		}

	}

}
