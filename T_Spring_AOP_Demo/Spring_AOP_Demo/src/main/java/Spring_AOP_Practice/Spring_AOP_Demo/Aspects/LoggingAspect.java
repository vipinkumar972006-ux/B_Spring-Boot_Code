package Spring_AOP_Practice.Spring_AOP_Demo.Aspects;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(4)
public class LoggingAspect
{
    private final HttpServletRequest request;
    long startTime;
    public LoggingAspect(HttpServletRequest request)
    {

        this.request = request;
    }

    @Before("execution(* Spring_AOP_Practice.Spring_AOP_Demo.Service.Service.*(..))")
    public void LoggingAspect(JoinPoint joinPoint)
    {
        long starttime=System.currentTimeMillis();
        startTime=starttime;
        System.out.println("Http Method : "+request.getMethod());
        System.out.println("Request URI : "+request.getRequestURI());
        System.out.println("Method started : "+joinPoint.getSignature().getName());
        long beforemethodtime=System.currentTimeMillis();
        long totaltimebeforemethod=beforemethodtime-starttime;
        System.out.println("Total time Before Method Some task : "+totaltimebeforemethod);
    }
    @After("execution(* Spring_AOP_Practice.Spring_AOP_Demo.Service.Service.*(..))")
    public void AfterLogging(JoinPoint joinPoint)
    {
        System.out.println("Method Completed : "+joinPoint.getSignature().getName());
        long methodendtime=System.currentTimeMillis();
        long beforeandaftermethodtime=methodendtime-startTime;
        System.out.println("Total time Before and After Method Some task : "+beforeandaftermethodtime);
        System.out.println("Logging Successfull...");
    }

}
