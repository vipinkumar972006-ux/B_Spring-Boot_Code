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
@Order(1)
@Component
public class AuthenticationFilter implements Filter //Es Filter me check karte hai ki login jo karta hai bo actually me us ne signup pahale kiya tha ki nhi .
{

    private final String validToken = "student123";//ye pahale se signup kiya hua hai.

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain) throws IOException, ServletException
    {

        System.out.println("AuthenticationFilter Start...");
        HttpServletRequest req = (HttpServletRequest) request;

        HttpServletResponse res = (HttpServletResponse) response;
        String token = req.getHeader("Authorization");

        if (token == null || !token.equals(validToken)) {

            res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

            res.getWriter().write("Authentication Failed! Invalid Token.");

            return;
        }

        chain.doFilter(request, response);
    }
}