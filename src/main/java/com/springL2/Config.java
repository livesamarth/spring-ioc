package com.springL2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class Config {

	@Bean
	@Scope("prototype")
	public Student getStudent()
	{
		return new Student();
	}
	
	@Bean
	@Scope("prototype")
	public Test getTest()
	{
		return new Test();
	}
}
