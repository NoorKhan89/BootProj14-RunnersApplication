package com.nt;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.annotation.Order;

@SpringBootApplication
public class BootProj14RunnersApplication {
	@Bean
	@Order(1)
	public CommandLineRunner createRunner1()
	{
		CommandLineRunner cr1 = (String args[])->{
			System.out.println("BootProj14RunnersApplication.createRunner1() :: (CR) ::");
		};
		return cr1;
	}
	
	@Bean
	@Order(100)
	public ApplicationRunner createRunner2()
	{
		ApplicationRunner ar1 = (ApplicationArguments args)->{
			System.out.println("BootProj14RunnersApplication.createRunner1() :: (AR) ::");
		};
		return (ApplicationRunner) ar1;
	}
	

	public static void main(String[] args) {
		SpringApplication.run(BootProj14RunnersApplication.class, args);
	}

}
