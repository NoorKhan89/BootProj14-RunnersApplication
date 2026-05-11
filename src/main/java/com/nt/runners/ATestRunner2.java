package com.nt.runners;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(10)
public class ATestRunner2 implements CommandLineRunner {
	
	public ATestRunner2()
	{
		System.out.println("----------------------------------------------");
		System.out.println("ATestRunner2() :: - Param Constructor()...");
	}
	@Override
	public void run(String... args) throws Exception {
		
		System.out.println("ATestRunner2.run()(CLR).");
		System.out.println("Args to String :: "+ Arrays.toString(args));
		
		System.out.println("----------------------------------------------");
	}

}
