package com.microservices.service1.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LogMethodParamAspect {

    private static final Logger logger = LoggerFactory.getLogger(LogMethodParamAspect.class);

    @Before("@annotation(com.microservices.service1.annotation.LogMethodParam)")
    public void logMethodParameters(JoinPoint joinPoint) {
        String traceId = MDC.get("traceId");
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getMethod().getName();
        Object[] args = joinPoint.getArgs();
        
        logger.info("[TraceID: {}] Method '{}' called with parameters: {}", 
                    traceId, methodName, Arrays.toString(args));
    }
}
