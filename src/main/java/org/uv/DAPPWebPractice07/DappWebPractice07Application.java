package org.uv.DAPPWebPractice07;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class DappWebPractice07Application {

	public static void main(String[] args) {
		SpringApplication.run(DappWebPractice07Application.class, args);
		System.out.println(new BCryptPasswordEncoder().encode("12345"));

	}

}
