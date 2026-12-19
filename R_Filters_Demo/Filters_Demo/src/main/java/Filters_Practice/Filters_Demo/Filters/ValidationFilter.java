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
@Order(4)
public class ValidationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException
    {
        System.out.println("ValidationFilter Start...");
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        if ("POST".equalsIgnoreCase(req.getMethod())) {

            String name = req.getParameter("name");
            String email = req.getParameter("email");

            if (name == null || name.trim().isEmpty()
                    || email == null || email.trim().isEmpty()) {

                res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                res.getWriter().write("Name and Email are required!");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}