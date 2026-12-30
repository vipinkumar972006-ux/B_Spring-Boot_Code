package Spring_AOP_Practice.Spring_AOP_Demo.Aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
@Order(5)
public class ExceptionLoggingAspect
{
    @AfterThrowing(
            pointcut = "execution(* Spring_AOP_Practice.Spring_AOP_Demo.Service.Service.*(..))",
            throwing = "exception"
    )
    public void ExceptionLoggingAspect(JoinPoint joinPoint,Throwable exception)
    {
        System.out.println("Exception Occured");
        System.out.println("Method Name : "+joinPoint.getSignature().getName());
        System.out.println("Exception Message : "+exception.getMessage());
        System.out.println("Exception Type : "+exception.getClass().getSimpleName());
        System.out.println("Error Time : "+ LocalDateTime.now());
    }
}
