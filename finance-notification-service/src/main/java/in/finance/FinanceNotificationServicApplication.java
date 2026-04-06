package in.finance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class FinanceNotificationServicApplication {

	public static void main(String[] args) {
		SpringApplication.run(FinanceNotificationServicApplication.class, args);
	}

}
