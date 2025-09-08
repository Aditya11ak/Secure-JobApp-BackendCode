package com.ChakreAditya.Spring_boot_rest.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // return type, fullyQualifiedClass-name.method-name, args

    @Before("execution(* com.ChakreAditya.Spring_boot_rest.Service.JobService.updateJob(..)) || execution(* com.ChakreAditya.Spring_boot_rest.Service.JobService.deleteJob(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info( jp.getSignature().getName()+" Method executed");
    }

    @Around("execution(* com.ChakreAditya.Spring_boot_rest.Service.JobService.getJob(..))")
    public Object performanceMonitoring(ProceedingJoinPoint jp){
        long start = System.currentTimeMillis();

        Object obj = null;
        try {
            obj = jp.proceed();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        long end = System.currentTimeMillis();

        LOGGER.info(jp.getSignature().getName() + "Method called");
        LOGGER.info("Time taken: "+ (end-start) + " ms");
        return obj;
    }

    @Around("execution(* com.ChakreAditya.Spring_boot_rest.Service.JobService.getJob(..)) && args(postId)")
    public Object validationAspect(ProceedingJoinPoint jp, int postId){

        if(postId<0){
            postId *= -1;
        }

        Object obj;

        try {
            obj =jp.proceed(new Object[]{postId});
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        return obj;

    }

}
