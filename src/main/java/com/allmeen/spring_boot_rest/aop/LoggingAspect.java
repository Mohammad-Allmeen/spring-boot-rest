/*
In Java, log usually refers to logging, which means:
Recording information about a program’s execution (events, errors, warnings, debugging messages) for monitoring and troubleshooting purpose

Logging helps developers->

Debug issues
Track application behavior
Monitor production systems
Audit system activity


--> Purpose of Logger in Aspect-Oriented Programming (AOP)
First, what is AOP?

Aspect-Oriented Programming (AOP) is a programming paradigm used to separate cross-cutting concerns from business logic.

What are Cross-Cutting Concerns?
These are functionalities that affect multiple parts of an application, such as:
Logging
Security
Transaction management
Performance monitoring



*/

package com.allmeen.spring_boot_rest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    //Syntax of the AOP annotations -> returntype, className.methodName(args)

   // @Before("execution(* com.allmeen.spring_boot_rest.service.JobService.*(. .))") // this works for all the method
  //  @Before("execution(* com.allmeen.spring_boot_rest.service.JobService.getJob(. .))") // for any specific method

    @Before("execution(* com.allmeen.spring_boot_rest.service.JobService.getJob(. .)) || execution(* com.allmeen.spring_boot_rest.service.JobService.getAllJobs(. .))")
    public void logmethodCall(JoinPoint jb){ // this will give the method name means which method was called
        LOGGER.info("Method Called: "+ jb.getSignature().getName());
    }

    @After("execution(* com.allmeen.spring_boot_rest.service.JobService.getJob(. .)) || execution(* com.allmeen.spring_boot_rest.service.JobService.getAllJobs(. .))")
    public void logmethodExecuted(JoinPoint jb){
        LOGGER.info("Method Executed: " + jb.getSignature().getName());
    }

}



/*
Real-Life Example

Imagine a banking system:

You want to:

Log every transaction

Log every login attempt

Log every exception

Instead of modifying 50 service classes, you:

Create one Logging Aspect

Apply it across all services

This improves:
✔ Code cleanliness
✔ Maintainability
✔ Scalability
✔ Separation of concerns
 */