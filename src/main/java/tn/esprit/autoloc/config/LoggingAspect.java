package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    // Question 1.1 : avant chaque méthode de la couche service
    @Before("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logAvantMethode(JoinPoint joinPoint) {
        String nomMethode = joinPoint.getSignature().getName();
        Object[] parametres = joinPoint.getArgs();
        log.info("[LOGGING] Appel de la méthode : {} | Paramètres : {}",
                nomMethode, Arrays.toString(parametres));
    }

    // Question 1.2 : après chaque méthode de la couche service
    @After("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logApresMethode(JoinPoint joinPoint) {
        log.info("[LOGGING] Fin d'exécution de la méthode : {}",
                joinPoint.getSignature().getName());
    }
}
