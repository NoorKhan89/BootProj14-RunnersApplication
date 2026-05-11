package com.nt.runners;

import java.util.Set;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Component
@Order(13)
public class BTestRunner2 implements ApplicationRunner {
public BTestRunner2()
{
	System.out.println("BTestRunner2.TestRunner2() :: - Param Constructor");
}

	@Override
	public void run(ApplicationArguments args) throws Exception {
		
		System.out.println("BTestRunner2.run() (AR)");
		System.out.println("Non - option ARGS :: " + args.getNonOptionArgs());
		Set<String> names = args.getOptionNames();
		System.out.println("Option args are :: " );
		
		for(String name:names)
		{
			System.out.println(name +"-----"+args.getOptionValues(name));
		}
	}

}
