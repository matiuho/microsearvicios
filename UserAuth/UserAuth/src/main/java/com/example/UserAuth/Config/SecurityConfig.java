package com.example.UserAuth.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer; // ⬅️ IMPORTACIÓN
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher; // ⬅️ ¡ESTA ES LA CLAVE!
// Importaciones para JWT/OAuth necesarias (PasswordEncoder, AuthenticationManager, etc.)

/**
 * Clase de configuración de seguridad para el microservicio UserAuth.
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // --- 1. MÉTODO PARA IGNORAR COMPLETAMENTE LAS RUTAS (SOLUCIÓN AL 401) ---
    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return (web) -> web.ignoring()
            // Usando la clase importada correctamente
            .requestMatchers(new AntPathRequestMatcher("/api/v1/users/**"));
    }
    
    // --- 2. CADENA DE FILTROS DE SEGURIDAD (PARA RUTAS AUTENTICADAS) ---
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(authorize -> authorize
                
                .requestMatchers("/api/v1/users/**").permitAll() 
                .requestMatchers("/api/v1/auth/**").permitAll()
                
                .anyRequest().authenticated()
            );

        return http.build();
    }
    
    // Aquí irían otros Beans como PasswordEncoder, AuthenticationManager, etc.
}