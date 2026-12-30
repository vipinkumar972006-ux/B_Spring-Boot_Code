package Interceptor_Practice.Interceptor_Demo.Interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
// ye recode rakhega ki kon se Request aai and complete hone me kitna time laga .
public class LoggingInterceptor implements HandlerInterceptor
{
    private static final String START_TIME = "startTime";
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception
    {
        long startTime=System.currentTimeMillis();
        request.setAttribute(START_TIME,startTime);
        System.out.println("================Request Started==========");
        System.out.println(startTime);
        System.out.println("URL : "+request.getRequestURI());
        System.out.println("HttpMethod : "+request.getMethod());
        return true;
    }
    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex)
    {
        long startTime = (long) request.getAttribute(START_TIME);
        long totalTime = System.currentTimeMillis() - startTime;
        System.out.println("Request Completed");
        System.out.println("Status: " + response.getStatus());
        System.out.println("Total Time: " + totalTime + " ms");
    }

}
