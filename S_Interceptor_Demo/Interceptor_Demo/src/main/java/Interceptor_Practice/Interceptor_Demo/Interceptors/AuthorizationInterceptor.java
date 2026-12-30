package Interceptor_Practice.Interceptor_Demo.Interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
//In this We decide which role access resources.
public class AuthorizationInterceptor implements HandlerInterceptor
{
    @Override
    public  boolean preHandle(HttpServletRequest request,
                              HttpServletResponse response,
                              Object handler) throws Exception
    {
       String role= request.getHeader("X-role");
       if(!role.equals("admin"))
       {
          response.setStatus(403); //403=Login ho sakta hai ,lekin permission nhi hain.
          response.getWriter().println("You have no permission to access this resource...");
          return false;
       }
       return true;
    }
}
