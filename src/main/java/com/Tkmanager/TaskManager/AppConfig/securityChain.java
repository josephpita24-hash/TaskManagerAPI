package com.Tkmanager.TaskManager.AppConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.web.cors.CorsUtils;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
@EnableWebSecurity
public class securityChain {

        private final MongoPersistentTokenRepositoryImpl mongoTokenRepository;
        private final com.Tkmanager.TaskManager.Services.CostomUserDetail userDetailsService;

        // Spring autowires your custom MongoDB token repository here
        public securityChain(MongoPersistentTokenRepositoryImpl mongoTokenRepository,
                        com.Tkmanager.TaskManager.Services.CostomUserDetail userDetailsService) {
                this.mongoTokenRepository = mongoTokenRepository;
                this.userDetailsService = userDetailsService;
        }

        @Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf(csrf -> csrf.disable())
        
        // Enable HTTP Basic for Postman / API clients
        .httpBasic(httpBasic -> httpBasic
            .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
        )
        
        // Keep form login for browser-based login
        .formLogin(Customizer.withDefaults())
        
        .oauth2Login(Customizer.withDefaults())
        
        .authorizeHttpRequests(auth -> auth
            .requestMatchers(CorsUtils::isPreFlightRequest).permitAll()
            .requestMatchers("/login", "/register", "/images/**").permitAll()
            .anyRequest().authenticated()
        )
        
        .exceptionHandling(exception -> exception
            .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
        );

    return http.build();
}


}
