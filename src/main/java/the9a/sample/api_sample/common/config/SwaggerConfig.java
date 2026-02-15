package the9a.sample.api_sample.common.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
public class SwaggerConfig {

	@Order(10000000)
	@Bean
	GroupedOpenApi apiGroup() {

		return GroupedOpenApi.builder().group("Api") // api 그룹
				.pathsToMatch("/**") // 모든 경로 포함
				.pathsToExclude("/testSupport/**").pathsToExclude("/**/batch/**").build();

	}

	@Order(11000000)
	@Bean
	GroupedOpenApi batchGroup() {

		return GroupedOpenApi.builder().group("Batch") // Batch 그룹
				.pathsToMatch("/**/batch/**") // 뭐든간에... /batch/ 포함
				.build();

	}

	@Order(Integer.MAX_VALUE)
	@Bean
	GroupedOpenApi testSupportGroup() {

		return GroupedOpenApi.builder().group("TEST Support").pathsToMatch("/testSupport/**").build();

	}

}
