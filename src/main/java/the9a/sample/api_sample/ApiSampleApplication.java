package the9a.sample.api_sample;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableAsync
@EnableScheduling
@SpringBootApplication
@ComponentScan(basePackages = { "the9a.springframework", "the9a.sample" })
public class ApiSampleApplication {

	public static void main(String[] args) {

		SpringApplication.run(ApiSampleApplication.class, args);

	}

}
