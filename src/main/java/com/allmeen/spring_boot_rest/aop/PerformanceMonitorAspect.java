package com.allmeen.spring_boot_rest.aop;
/*
"Around" advice is a type of AOP advice that runs around a method execution — meaning:

It executes before the method

It executes after the method

It can control whether the method runs at all

It can change the return value or throw exceptions
 */
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class PerformanceMonitorAspect {

    // Around advice is used to basically
    private static final Logger LOGGER= LoggerFactory.getLogger(PerformanceMonitorAspect.class);

    @Around("execution(* com.allmeen.spring_boot_rest.service.JobService.*(. .))")
    public Object monitorTime(ProceedingJoinPoint jb) throws Throwable { // for around Advice its compulsory to return the object and process method return the object

        long start = System.currentTimeMillis();

        Object obj = jb.proceed(); // process is called to execute the target method

        long end = System.currentTimeMillis();

       // System.out.println("Time taken: " + (end - start) + "ms");

        // method if you want to print the method name
        System.out.println("Time taken by: "+ jb.getSignature().getName()+" is: " + (end - start) + "ms");

        return obj;
    }
}
