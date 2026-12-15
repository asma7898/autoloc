package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    private static final long SEUIL_MS = 1000;

    // Question 2 : intercepte toutes les méthodes du package service
    @Around("execution(* tn.esprit.autoloc.service.*.*(..))")
    public Object mesurerTempsExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();

        Object resultat = joinPoint.proceed();   // exécution de la méthode interceptée

        long duree = System.currentTimeMillis() - debut;
        String nomMethode = joinPoint.getSignature().getName();
        log.info("[PERFORMANCE] Méthode : {} | Temps d'exécution : {} ms", nomMethode, duree);

        if (duree > SEUIL_MS) {
            log.warn("[PERFORMANCE] ATTENTION : la méthode {} a dépassé {} ms ({} ms)",
                    nomMethode, SEUIL_MS, duree);
        }
        return resultat;                          // on retourne le résultat de la méthode
    }
}
