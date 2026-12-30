package Interceptor_Practice.Interceptor_Demo.Interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ValidationInterceptor implements HandlerInterceptor
{
    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception
    {
       String name= request.getHeader("name");
       int age=request.getIntHeader("age");
       String address=request.getHeader("address");
       if(name.isBlank()&&address.isBlank())
       {
           response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
           response.getWriter().println("name,age and address is required...");
           return false;
       }
       try
       {
                if(age<18)
                {
                    throw new Exception("Age must be greater than 18");
                }
       }
       catch (Exception e)
       {
           response.setStatus(400);
           response.getWriter().write("Invalid Age...");
           return false;
       }
        return true;
    }
}
