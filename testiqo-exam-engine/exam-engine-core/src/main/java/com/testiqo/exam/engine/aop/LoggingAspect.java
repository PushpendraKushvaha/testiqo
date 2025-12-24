package com.testiqo.exam.engine.aop;

import java.util.Arrays;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
  private final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

  @Pointcut("execution(* com.testiqo.exam.engine.controller..*(..))")
  public void controllerMethods() {}

  @Pointcut("execution(* com.testiqo.exam.engine.handler..*(..))")
  public void handlerMethods() {}

  @Pointcut("execution(* com.testiqo.exam.engine.service..*(..))")
  public void serviceMethods() {}

  @Before("controllerMethods()")
  public void logControllerMethodEntry(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.info("{} @{} method -- START", className, methodName);
    log.info("Request received params: {}", Arrays.toString(joinPoint.getArgs()));
  }

  @After("controllerMethods()")
  public void logControllerMethodExit(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.info("{} @{} method -- END", className, methodName);
  }

  @Before("handlerMethods()")
  public void logHandlerMethodEntry(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.info("{} @{} method -- START", className, methodName);
    log.info("Request received params: {}", Arrays.toString(joinPoint.getArgs()));
  }

  @After("handlerMethods()")
  public void logHandlerMethodExit(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.info("{} @{} method -- END", className, methodName);
  }

  @Before("serviceMethods()")
  public void logServiceMethodEntry(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.info("{} @{} method -- START", className, methodName);
    log.info("Request received params: {}", Arrays.toString(joinPoint.getArgs()));
  }

  @After("serviceMethods()")
  public void logServiceMethodExit(JoinPoint joinPoint) {
    String className = joinPoint.getTarget().getClass().getSimpleName();
    String methodName = joinPoint.getSignature().getName();
    log.info("{} @{} method -- END", className, methodName);
  }
}
