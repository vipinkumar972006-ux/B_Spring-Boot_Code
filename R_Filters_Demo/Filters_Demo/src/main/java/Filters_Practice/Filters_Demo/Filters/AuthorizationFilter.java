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
@Order(2)
public class AuthorizationFilter implements Filter //es filter ki help se min dekha sakta hu ki admin ko kya dikhna hai and User ko kya dikhna hai.
                                                    // kya kya controlles ushe dena hai.
{
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException
    {
        System.out.println("AuthorizationFilter Start...");
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;

        String role = req.getHeader("Role");
        String method = req.getMethod();

        if ("ADMIN".equals(role)) {
            chain.doFilter(request, response);
            return;
        }

        if ("USER".equals(role) && "GET".equalsIgnoreCase(method)) {
            chain.doFilter(request, response);
            return;
        }

        res.setStatus(HttpServletResponse.SC_FORBIDDEN);
        res.getWriter().write("Access Denied! You don't have permission.");
    }
}