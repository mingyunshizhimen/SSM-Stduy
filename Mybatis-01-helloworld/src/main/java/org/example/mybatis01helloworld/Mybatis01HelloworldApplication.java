package org.example.mybatis01helloworld;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("org.example.mybatis01helloworld.Entity.Mapper")

public class Mybatis01HelloworldApplication {

	public static void main(String[] args) {
		SpringApplication.run(Mybatis01HelloworldApplication.class, args);
	}

}
