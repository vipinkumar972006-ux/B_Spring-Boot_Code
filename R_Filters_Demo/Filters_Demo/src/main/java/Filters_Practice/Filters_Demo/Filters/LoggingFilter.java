package Filters_Practice.Filters_Demo.Filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@Order(3)
public class LoggingFilter implements Filter //Ye filter har request aur response ki details console mein print karega.
{

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException
    {
        System.out.println("LoggingFilter Start...");
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        long startTime = System.currentTimeMillis();

        System.out.println("========== REQUEST DETAILS ==========");
        System.out.println("URL: " + req.getRequestURL());
        System.out.println("Method: " + req.getMethod());
        System.out.println("Request Time: " + new java.util.Date());

        try {
            chain.doFilter(request, response);
        } finally {
            long endTime = System.currentTimeMillis();

            System.out.println("========== RESPONSE DETAILS ==========");
            System.out.println("Status Code: " + res.getStatus());
            System.out.println("Processing Time: " + (endTime - startTime) + " ms");
            System.out.println("======================================");
        }
    }
}