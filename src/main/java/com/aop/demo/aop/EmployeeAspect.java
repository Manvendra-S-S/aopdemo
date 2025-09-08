package com.aop.demo.aop;

import java.util.Date;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class EmployeeAspect {

//AOP has interceptors which can intercept applicaton and its methods , so AOP uses interceptors 
	
//	A Cross-Cutting Concern is a feature or functionality that affects multiple parts of an application but is not central to the business logic 
//	Eg: Logging ,Authentication / Authorization,Exception Handling,Transaction Management,Caching,Security
//	Why it's called "cross-cutting"?
//	Because it "cuts across" multiple layers (like controller, service, DAO) and is reused in different places.
	
	@Before(value = "execution(* com.aop.demo.controller.EmployeeController.*(..))") // everthing inside "" is a "Q)pointcut" expression
	//will intercept all the methods falling under the above pointcut expression and will be called as "Q)JoinPoint"  : a place where aspect can be plugged in  
	public void beforeAdvice(JoinPoint joinpoint) {  //whole methods id called "Q)advice"
		System.out.println("request to" + joinpoint.getSignature() + " started at " + new Date().getTime());
	}

	
	@After(value = "execution(* com.aop.demo.controller.EmployeeController.*(..))") 
	public void afterAdvice(JoinPoint joinpoint) {
		System.out.println("request to" + joinpoint.getSignature() + " ended at " + new Date().getTime());
	}
	
	
	
	@Around("execution(* com.aop.demo.controller.EmployeeController.*(..))")
	public Object aroundAdvice(ProceedingJoinPoint  joinPoint) throws Throwable{
		long start = System.currentTimeMillis();
			Object proceed = joinPoint.proceed();
		System.out.println(joinPoint.getSignature()+" executed in "+ (System.currentTimeMillis()-start));
		return proceed;
	}
	
	//Theory
	//"Q)Aspect" is a class which needs to be annotated with @Component and @Aspect in which we define Pointcuts(expressions) and Advices(methods) .
	//"Q)@Before"   advice creates the proxy of that method of and execute the join point but does not have the ability to prevent the execution flow(unless throws an exception)
	//	"Q)@After" Advice to be executed regardless join point exits(normal or exception return), it donot have power to show exception , proxy is created once method is completed and advice is created
	// "Q)@AfterReturning" advice to be executed after a JoinPoint completed normally , it called after @After advice 
	// "Q)@AfterThrowing" advice to be executed after a JoinPointt returns exception , @AfterThrowing is called before @After
	//@Around  uses ProceedingJoinPoint . Most powerful advice , is 1) capable of  catching  return + exception and you need you return from JoinPOint whatever required . 2)  joinPoint.proceed() will run methods otherwise real method will not be executed   .
	//3)joinPoint.proceed can be called multiple times 4) you can change the parameter of object[] to be passed in real method Hence you need to be very care-full while using @Around , use judiciously
}
