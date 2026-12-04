package com.example.veterinaria.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;

// Filtro que muestra en consola cada peticion y su tiempo de respuesta.
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        Instant start = Instant.now();
        System.out.println("[CustomFilter] " + request.getMethod() + " " + request.getRequestURI());

        if ("true".equalsIgnoreCase(request.getHeader("X-BLOCK"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Peticion bloqueada por RequestLoggingFilter");
            return;
        }

        // Guarda la respuesta en memoria para poder agregar la cabecera antes de enviarla.
        ContentCachingResponseWrapper respuesta = new ContentCachingResponseWrapper(response);
        filterChain.doFilter(request, respuesta);

        long tiempo = Duration.between(start, Instant.now()).toMillis();
        respuesta.addHeader("X-Processed-Time-Millis", String.valueOf(tiempo));
        System.out.println("[CustomFilter] Estado " + respuesta.getStatus() + " en " + tiempo + " ms");
        respuesta.copyBodyToResponse();
    }
}
