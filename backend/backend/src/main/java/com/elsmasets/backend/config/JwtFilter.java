package com.elsmasets.backend.config;

import com.elsmasets.backend.repository.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;

    /// Intercepta cada petición HTTP y verifica el token JWT
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        // Obtiene el header Authorization de la petición
        final String authHeader = request.getHeader("Authorization");

        // Si no hay header o no empieza por "Bearer " deja pasar la petición
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // Extrae el token quitando el prefijo "Bearer "
        final String token = authHeader.substring(7);

        try {
            // Extrae el email del token
            final String email = jwtUtil.extraerEmail(token);

            // Si hay email y no hay autenticación previa en el contexto
            if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                // Busca el usuario en la base de datos
                usuarioRepository.findByEmail(email).ifPresent(usuario -> {

                    // Valida el token
                    if (jwtUtil.validarToken(token, email)) {

                        // Crea la autenticación y la guarda en el contexto de seguridad
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        User.withUsername(email)
                                                .password("")
                                                .authorities("ROLE_" + usuario.getRol().getNombre())
                                                .build(),
                                        null,
                                        List.of(() -> "ROLE_" + usuario.getRol().getNombre())
                                );
                        authToken.setDetails(
                                new WebAuthenticationDetailsSource().buildDetails(request)
                        );
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                });
            }
        } catch (Exception e) {
            // Si el token es inválido simplemente no autenticamos
        }

        filterChain.doFilter(request, response);
    }
}