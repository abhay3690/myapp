package com.recat.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.util.List;

@Component
public class DomainFilter implements Filter {
    private final List<String> allowedDomains = List.of("admin.myapp.com", "user.myapp.com");

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        String origin = request.getHeader("Origin");

        if (origin != null && allowedDomains.stream().noneMatch(origin::contains)) {
            ((HttpServletResponse) res).sendError(HttpServletResponse.SC_FORBIDDEN, "Domain not allowed");
            return;
        }
        chain.doFilter(req, res);
    }
}
