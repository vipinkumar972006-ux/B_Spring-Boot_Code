package Spring_AOP_Practice.Spring_AOP_Demo.Aspects;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class SecurityCheckingAspect
{
    private final HttpServletRequest request;
    public SecurityCheckingAspect(HttpServletRequest request)
    {
        this.request=request;
    }
    @Before("execution(* Spring_AOP_Practice.Spring_AOP_Demo.Service.Service.*(..))")
    public void SecurityCheckingAspect()
    {
        String pinnumber=request.getHeader("pinnumber");
        if(pinnumber.isEmpty() || !pinnumber.equals("1234"))
        {
            throw new RuntimeException("Pinnumber Not Found...");
        }
        System.out.println("Security Check Passed");
    }
}
