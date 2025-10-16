package edu.cibertec.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditoriaSonidoAspect {

    @Pointcut("execution(* edu.cibertec.entity..*.emitirSonido(..))")
    public void cuandoAnimalEmiteSonido(){}

    @Before("cuandoAnimalEmiteSonido()")
    public void antesDeEmitir(JoinPoint jp) {
        String clase   = jp.getSignature().getDeclaringTypeName().split("\\.")[3];
        String metodo  = jp.getSignature().getName();
        Object[] args  = jp.getArgs();

        System.out.println("[AOP-BEFORE] Clase: " + clase + " | Método: " + metodo);
        for (Object arg : args) {
            System.out.println("[AOP-BEFORE] Param: " + arg);
        }
    }

    @AfterReturning(pointcut = "cuandoAnimalEmiteSonido()", returning = "ret")
    public void despuesDeEmitir(Object ret) {
        System.out.println("[AOP-AFTER] Sonido retornado: " + ret);
    }

    @AfterThrowing(pointcut = "cuandoAnimalEmiteSonido()", throwing = "ex")
    public void errorAlEmitir(Exception ex) {
        System.out.println("[AOP-ERROR] Ocurrió un problema al emitir sonido: " + ex.getMessage());
    }
}
