package com.nt.runners;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(5)
public class TestRunner1 implements CommandLineRunner {
	
	public TestRunner1()
	{
		System.out.println("TestRunner1() :: - Param Constructor()...");
	}
	@Override
	public void run(String... args) throws Exception {
		
		System.out.println("TestRunner1.run()(CLR).");
		System.out.println("Args to String :: "+ Arrays.toString(args));
		
		System.out.println("----------------------------------------------");
	}

}
