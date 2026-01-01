package com.bodega.sistema_inventario.SecurityConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.cors.CorsConfiguration;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // RUTAS PÚBLICAS (acceso sin login)
                .requestMatchers(
                    "/login",               // Tu LoginView de Vaadin
                    "/VAADIN/**",           // Recursos internos de Vaadin
                    "/frontend/**",         // Archivos frontend
                    "/webjars/**",          // Dependencias web
                    "/icons/**",            // Iconos
                    "/images/**",           // Imágenes
                    "/styles/**"            // Estilos CSS
                ).permitAll()
                // TODAS LAS DEMÁS RUTAS requieren autenticación
                .anyRequest().authenticated()
            )
            // CONFIGURACIÓN CORS para DevTools (si usas puerto 8082)
            .cors(cors -> cors.configurationSource(request -> {
                CorsConfiguration config = new CorsConfiguration();
                config.setAllowedOrigins(List.of("http://localhost:8082")); // Cambia si usas otro puerto
                config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
                config.setAllowedHeaders(List.of("*"));
                config.setAllowCredentials(true);
                return config;
            }))
            // CONFIGURACIÓN DE LOGIN (usando tu LoginView de Vaadin)
            .formLogin(form -> form
                .loginPage("/login")           // Ruta de tu LoginView
                .defaultSuccessUrl("/", true)  // Tras login exitoso, va a MainView
                .failureUrl("/login?error")    // Si falla el login
                .permitAll()
            )
            // CONFIGURACIÓN DE LOGOUT
            .logout(logout -> logout
                .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                .logoutSuccessUrl("/login?logout")  // Tras logout, vuelve al login
                .permitAll()
            )
            // CONFIGURACIÓN CSRF (crítica para Vaadin)
            .csrf(csrf -> csrf
                .ignoringRequestMatchers(
                    "/VAADIN/**",     // Vaadin maneja CSRF internamente
                    "/login",         // El formulario de login
                    "/logout"         // La acción de logout
                )
            );
        
        return http.build();
    }

    // USUARIO DE PRUEBA (en memoria) - Cambia esto por tu base de datos después
    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
            .username("admin")
            .password(passwordEncoder().encode("admin123")) // Contraseña codificada
            .roles("ADMIN")
            .build();
        
        // Puedes agregar más usuarios aquí si necesitas
        // UserDetails user = User.builder()...
        
        return new InMemoryUserDetailsManager(admin);
    }

    // ENCRIPTADOR DE CONTRASEÑAS (obligatorio)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}