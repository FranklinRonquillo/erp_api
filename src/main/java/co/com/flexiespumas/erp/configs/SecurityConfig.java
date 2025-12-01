package co.com.flexiespumas.erp.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Desactiva CSRF para APIs
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/login",
                    "/auth/**",
                    "/swagger-ui/**",
                    "/v3/api-docs/**",
                    "/error"
                ).permitAll() // permite acceso libre a estas rutas
                .anyRequest().permitAll() // (si deseas dejar todo abierto por ahora)
                //.anyRequest().authenticated() // si quieres proteger el resto
            );
        return http.build();
    }
}
