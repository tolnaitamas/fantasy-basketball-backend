package io.github.tolnaitamas.fantasybasketball.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

/**
 * Main security configuration class for the application.
 * This class defines the security protocols, including dynamic CORS settings, CSRF protection
 * (disabled for stateless API), session management policies, and the specific
 * authorization rules for different API endpoints.
 */
@Configuration
public class SecurityConfig {

    /** * The custom JWT filter used to authenticate requests via tokens.
     */
    private final JwtAuthFilter jwtAuthFilter;

    /** * A list of allowed origins for Cross-Origin Resource Sharing (CORS).
     * The values are dynamically loaded from the application.properties or application.yml file.
     */
    @Value("${app.cors.allowed-origins}")
    private List<String> allowedOrigins;

    /**
     * Constructs the SecurityConfig with the necessary JWT filter dependency.
     *
     * @param jwtAuthFilter the {@link JwtAuthFilter} to be integrated into the security chain
     */
    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    /**
     * Provides the password encoding algorithm for the application.
     * Uses {@link BCryptPasswordEncoder}, which is a strong hashing function
     * incorporating a salt to protect against rainbow table attacks.
     *
     * @return a {@link PasswordEncoder} instance using ByCrypt
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configures the {@link SecurityFilterChain} which defines the sequence of security filters.
     * This method specifies:
     * <ul>
     * <li>Which endpoints are public (registration, login).</li>
     * <li>That all other requests require authentication.</li>
     * <li>Stateless session management (no JSESSIONID).</li>
     * <li>Integration of the {@link JwtAuthFilter} before the standard login filter.</li>
     * </ul>
     *
     * @param http the {@link HttpSecurity} object to configure
     * @return the built {@link SecurityFilterChain}
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http
                .cors(Customizer.withDefaults())
                .csrf(AbstractHttpConfigurer::disable)

                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/users/register-with-league",
                                "/api/users/login",
                                "/api/users/register-and-create-league")
                        .permitAll()

                        .anyRequest().authenticated()
                )
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    /**
     * Defines the CORS (Cross-Origin Resource Sharing) configuration.
     * This bean ensures that the frontend application can securely communicate with the
     * backend API. The allowed origins are injected dynamically from application properties,
     * allowing for flexible deployment environments without code changes.
     *
     * @return a {@link CorsConfigurationSource} containing the CORS rules
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(allowedOrigins);

        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));

        configuration.setAllowedHeaders(List.of("*"));

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}