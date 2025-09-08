package com.aop.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
public class AopDemo {

	public static void main(String[] args) {
		SpringApplication.run(AopDemo.class, args);
	}

}
