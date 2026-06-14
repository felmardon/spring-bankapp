package com.bankapp.interceptor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Unit tests for interceptor classes.
 */
@DisplayName("Interceptor Tests")
class InterceptorTests {

    @Test
    @DisplayName("RequestLoggingInterceptor should be instantiable")
    void testRequestLoggingInterceptorInstantiable() {
        RequestLoggingInterceptor interceptor = new RequestLoggingInterceptor();
        assertNotNull(interceptor);
    }

    @Test
    @DisplayName("RequestLoggingInterceptor should be annotated with @Component")
    void testRequestLoggingInterceptorHasComponentAnnotation() {
        assertTrue(RequestLoggingInterceptor.class.isAnnotationPresent(Component.class));
    }

    @Test
    @DisplayName("RequestLoggingInterceptor should implement HandlerInterceptor")
    void testRequestLoggingInterceptorImplementsHandlerInterceptor() {
        assertTrue(HandlerInterceptor.class.isAssignableFrom(RequestLoggingInterceptor.class));
    }

    @Test
    @DisplayName("RequestLoggingInterceptor should have preHandle method")
    void testRequestLoggingInterceptorHasPreHandleMethod() throws NoSuchMethodException {
        assertNotNull(RequestLoggingInterceptor.class.getMethod("preHandle",
                jakarta.servlet.http.HttpServletRequest.class,
                jakarta.servlet.http.HttpServletResponse.class,
                Object.class));
    }

    @Test
    @DisplayName("RequestLoggingInterceptor should have postHandle method")
    void testRequestLoggingInterceptorHasPostHandleMethod() throws NoSuchMethodException {
        assertNotNull(RequestLoggingInterceptor.class.getMethod("postHandle",
                jakarta.servlet.http.HttpServletRequest.class,
                jakarta.servlet.http.HttpServletResponse.class,
                Object.class,
                org.springframework.web.servlet.ModelAndView.class));
    }

    @Test
    @DisplayName("RequestLoggingInterceptor should have afterCompletion method")
    void testRequestLoggingInterceptorHasAfterCompletionMethod() throws NoSuchMethodException {
        assertNotNull(RequestLoggingInterceptor.class.getMethod("afterCompletion",
                jakarta.servlet.http.HttpServletRequest.class,
                jakarta.servlet.http.HttpServletResponse.class,
                Object.class,
                Exception.class));
    }
}
