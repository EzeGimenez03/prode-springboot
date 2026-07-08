package com.gimenez.prode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(
		exclude = DataSourceAutoConfiguration.class
)
public class ProdeApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProdeApplication.class, args);
	}

}
