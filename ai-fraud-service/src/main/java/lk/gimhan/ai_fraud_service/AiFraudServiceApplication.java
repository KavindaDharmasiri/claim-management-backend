package lk.gimhan.ai_fraud_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EntityScan(basePackages = {"lk.gimhan.common_lib.entity"})
public class AiFraudServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiFraudServiceApplication.class, args);
	}

}
