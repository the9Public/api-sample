package the9a.sample.api_sample.common.config;

import java.net.http.HttpClient;
import java.time.Duration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.client.BufferingClientHttpRequestFactory;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import the9a.sample.api_sample.common.interceptor.RestClientInterceptor;

@Configuration
public class RestClientConfig {

	@Value("#{ '${service.akc.use-real-connection}'.equalsIgnoreCase('Y') }")
	private Boolean useRealConnection;
	@Autowired
	RestClientInterceptor restClientInterceptor;

	@Bean
	@Primary
	RestClient.Builder restClientBuilder() {

		return RestClient.builder();

	}

	@Bean
	@Qualifier("ORGClient")
	RestClient restClient(RestClient.Builder builder) {

		HttpClient httpClient = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5))
				.version(HttpClient.Version.HTTP_2).build();

		JdkClientHttpRequestFactory factory = new JdkClientHttpRequestFactory(httpClient);

		String URI = useRealConnection ? "https://www.ORG.co.kr" : "https://testwww.ORG.co.kr";

		return builder.requestFactory(new BufferingClientHttpRequestFactory(factory))
				.requestInterceptor(restClientInterceptor).baseUrl(URI).build();

	}

}
