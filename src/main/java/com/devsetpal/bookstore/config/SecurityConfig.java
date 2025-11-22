package com.devsetpal.bookstore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        // 🔑 Permit access to the H2 Console
                        .requestMatchers("/h2-console/**").permitAll()

                        // Public access to static content and the main pages
                        .requestMatchers("/", "/login", "/register", "/css/**", "/js/**", "/images/**").permitAll()

                        // Admin access only for management pages
                        .requestMatchers("/admin/**").hasAuthority("ADMIN")

                        // Require authentication for all other requests (like /cart, /checkout)
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login") // The URL for our custom login form
                        .defaultSuccessUrl("/", true) // Redirect after successful login
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/h2-console/**")// 🛡️Disable CSRF for simplicity in development (enable later!)
                )
                .headers(headers -> headers
                    // 🖼️Allow the H2 Console to load in a frame
                        .frameOptions(frameOptions -> frameOptions.sameOrigin()));

            return http.build();
    }


}