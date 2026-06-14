package com.bankapp.interceptor;

import java.util.Enumeration;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Logs incoming HTTP requests and outgoing responses.
 *
 * <p>From ch15's {@code MyRequestHandlerInterceptor}, modernized:
 * <ul>
 *   <li>{@code javax.servlet} → {@code jakarta.servlet}</li>
 *   <li>Log4j2 → SLF4J</li>
 *   <li>Registered as a Spring {@code @Component} so it can
 *       be injected into {@link com.bankapp.config.WebConfig}</li>
 * </ul>
 */
@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {
        log.debug("▸ {} {} from {}",
                request.getMethod(),
                request.getRequestURI(),
                request.getRemoteAddr());

        if (log.isTraceEnabled()) {
            Enumeration<String> paramNames = request.getParameterNames();
            while (paramNames.hasMoreElements()) {
                String name = paramNames.nextElement();
                log.trace("  param: {} = {}", name, request.getParameter(name));
            }
        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndView) {
        log.debug("◂ {} {} → status {}",
                request.getMethod(),
                request.getRequestURI(),
                response.getStatus());
    }

    @Override
    public void afterCompletion(HttpServletRequest request,
                                HttpServletResponse response,
                                Object handler,
                                Exception ex) {
        if (ex != null) {
            log.warn("Request {} {} completed with exception: {}",
                    request.getMethod(), request.getRequestURI(), ex.getMessage());
        }
    }
}
