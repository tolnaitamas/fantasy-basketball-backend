package io.github.tolnaitamas.fantasybasketball.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Security filter that intercepts every incoming HTTP request to validate JWT authentication.
 * This filter extends {@link OncePerRequestFilter} to ensure a single execution per request.
 * It extracts the Bearer token from the Authorization header, validates it, and sets the
 * Spring Security authentication context if the token is legitimate.
 */
@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    /** Utility for parsing, validating, and extracting claims from JSON Web Tokens. */
    private final JwtUtil jwtUtil;

    /**
     * Constructs the JwtAuthFilter with the required JWT utility.
     *
     * @param jwtUtil the {@link JwtUtil} instance used for token operations
     */
    public JwtAuthFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * Internal filter logic that processes the Authorization header.
     * If a valid Bearer token is found and no authentication is currently set in the
     * security context, it populates the context with the user's details.
     *
     * @param request     the incoming {@link HttpServletRequest}
     * @param response    the outgoing {@link HttpServletResponse}
     * @param filterChain the chain of remaining filters to be executed
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs during processing
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        String authHeader = request.getHeader("Authorization");

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        if (jwtUtil.validateToken(token) && SecurityContextHolder.getContext().getAuthentication() == null) {
            String username = jwtUtil.extractUsername(token);

            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                    username, null, new ArrayList<>()
            );

            SecurityContextHolder.getContext().setAuthentication(authToken);
        }

        filterChain.doFilter(request, response);
    }
}