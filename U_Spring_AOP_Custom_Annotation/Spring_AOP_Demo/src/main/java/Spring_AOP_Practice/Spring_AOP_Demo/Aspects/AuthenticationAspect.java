package Spring_AOP_Practice.Spring_AOP_Demo.Aspects;

import Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotations.Custom_AuthenticationAnnotation;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class AuthenticationAspect
{
    private final HttpServletRequest request;
    public AuthenticationAspect(HttpServletRequest request)
    {
        this.request=request;
    }
    //execution(return-type package.class.method(parameters))
//    @Before("@annotation(Spring_AOP_Practice.Spring_AOP_Demo.Custom_Annotation.Custom_AuthenticationAnnotation)")
    @Before("@annotation(customAuthenticationAnnotation)")
    public void Authentication(Custom_AuthenticationAnnotation customAuthenticationAnnotation) throws Exception {
        String user=request.getHeader("x-user");
        if(user==null || !user.equals("login"))
        {
            throw new Exception("Please Login First...");
        }
        System.out.println("Authentication Successfull...");
    }
}
