package Spring_AOP_Practice.Spring_AOP_Demo.Aspects;

import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.rmi.AccessException;

@Aspect
@Component
@Order(2)
public class AuthorizationAspect
{
    private final HttpServletRequest request;
    public AuthorizationAspect(HttpServletRequest request)
    {
        this.request=request;
    }

    @Before("execution(* Spring_AOP_Practice.Spring_AOP_Demo.Service.Service.deleteone.deleteall.update(..))")
    public void Authorization()
    {
        String role=request.getHeader("ROLE");
        if(role==null || !role.equals("admin"))
        {
            throw new RuntimeException("Access Denied:Admin only...");
        }
        System.out.println("Authorization Successfull...");
    }
}
