package dev.joao.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling // Essencial para o @Scheduled funcionar
public class MyFristWebApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyFristWebApiApplication.class, args);
	}

}
