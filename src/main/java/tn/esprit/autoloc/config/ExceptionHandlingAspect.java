package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExceptionHandlingAspect {

    // Question 3 : intercepte toutes les exceptions levées par les méthodes du package service
    @AfterThrowing(pointcut = "execution(* tn.esprit.autoloc.service.*.*(..))", throwing = "exception")
    public void gererException(JoinPoint joinPoint, Throwable exception) {
        log.error("[EXCEPTION] Méthode concernée : {}", joinPoint.getSignature().getName());
        log.error("[EXCEPTION] Type de l'exception : {}", exception.getClass().getName());
        log.error("[EXCEPTION] Message d'erreur : {}", exception.getMessage());
    }
}
