package com.example.veterinaria.filter;

import com.example.veterinaria.service.CustomUserDetailsService;
import com.example.veterinaria.service.JwtService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;

// Lee "Authorization: Bearer <token>" en las peticiones a /api/**.
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final CustomUserDetailsService usuarios;

    public JwtAuthenticationFilter(JwtService jwtService, CustomUserDetailsService usuarios) {
        this.jwtService = jwtService;
        this.usuarios = usuarios;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String cabecera = request.getHeader("Authorization");
        if (cabecera != null && cabecera.startsWith("Bearer ")) {
            try {
                // Si la firma no es correcta o el token vencio, se produce JwtException.
                String correo = jwtService.extractUsername(cabecera.substring(7));
                UserDetails usuario = usuarios.loadUserByUsername(correo);
                SecurityContextHolder.getContext().setAuthentication(
                        new UsernamePasswordAuthenticationToken(usuario, null, usuario.getAuthorities()));
            } catch (JwtException | IllegalArgumentException | UsernameNotFoundException ex) {
                // Sin autenticacion, Spring Security responde 401 en las rutas protegidas.
                SecurityContextHolder.clearContext();
            }
        }
        filterChain.doFilter(request, response);
    }
}
