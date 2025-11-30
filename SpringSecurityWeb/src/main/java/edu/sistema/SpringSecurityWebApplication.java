package edu.sistema;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;


@SpringBootApplication
@EnableFeignClients
public class SpringSecurityWebApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringSecurityWebApplication.class, args);
	}


}
