package com.emprestar.config;

import com.emprestar.repository.SuporteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(SuporteRepository suporteRepository) {
        return username -> suporteRepository.findByUsuario(username)
            .map(suporte -> User.withUsername(suporte.getUsuario())
                .password(suporte.getSenha())
                .roles("admin".equalsIgnoreCase(suporte.getNivelDeAcesso()) ? "ADMIN" : "SUPORTE")
                .build())
            .orElseThrow(() -> new UsernameNotFoundException("Suporte não encontrado: " + username));
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/api/auth/**",
                    "/api/usuarios/cadastro",
                    "/api/suportes/cadastro",
                    "/static/**",
                    "/css/**",
                    "/js/**",
                    "/img/**",
                    "/login.html",
                    "/cadastro.html",
                    "/index.html",
                    "/suporte.html"
                ).permitAll()
                .anyRequest().permitAll()
            )
            .formLogin(form -> form
                .loginPage("/login.html")
                .permitAll()
            )
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
