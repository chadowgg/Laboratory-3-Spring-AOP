package org.chdtu.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.chdtu.Pet;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(void org.chdtu.Cat.say()) || execution(void org.chdtu.Dog.say())")
    public void sayMethods() {}

    @Before("sayMethods()")
    public void beforeSay(JoinPoint joinPoint) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        log.info("{} викликає метод {}", className, methodName);
    }

    @After("sayMethods()")
    public void afterSay(JoinPoint joinPoint) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        log.info("{} викликав метод {}", className, methodName);
    }

    @Before("execution(void org.chdtu.Person.setPet(..)) && args(pet)")
    public void beforeSetPet(JoinPoint joinPoint, Pet pet) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        log.info("{} викликає функцію {} яка встановлює нове значення для Pet {}",
                className, methodName, pet
        );
    }

    @AfterReturning(
            pointcut = "execution(String org.chdtu.Person.getSurname())",
            returning = "result"
    )
    public void afterGetSurname(JoinPoint joinPoint, String result) {
        String className = joinPoint.getSignature().getDeclaringTypeName();
        String methodName = joinPoint.getSignature().getName();

        log.info("{} викликав функцію {} яка повернула значення {}",
                className, methodName, result
        );
    }
}
