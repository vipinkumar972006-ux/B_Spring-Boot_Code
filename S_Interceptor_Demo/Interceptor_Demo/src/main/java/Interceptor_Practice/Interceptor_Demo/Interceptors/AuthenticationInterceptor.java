package Interceptor_Practice.Interceptor_Demo.Interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
//In this We check Person already login or not.
public class AuthenticationInterceptor implements HandlerInterceptor
{
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception
    {
        String username=request.getHeader("X-User");
        if(username==null || !username.equals("vipinkumar972006@gmail.com") )
        {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Please Login First...");
            return false;
        }
        request.setAttribute("username",username);
        return true;
    }
}
