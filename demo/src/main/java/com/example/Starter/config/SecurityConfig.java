package com.example.Starter.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.Starter.jwt.AuthEntryPoint;
import com.example.Starter.jwt.JwtAuthocantitationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

   
    public static final String AUTHENTICATE = "/authenticate";
    public static final String REGISTER = "/register";
    public static final String REFRESHTOKEN ="/refreshToken";

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtAuthocantitationFilter jwtAuthocantitationFilter;

    @Autowired
    private AuthEntryPoint authEntryPoint;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

       http
    .csrf(csrf -> csrf.disable())
    .sessionManagement(session ->
        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
    )
    .authenticationProvider(authenticationProvider)
    .exceptionHandling(exception ->
        exception.authenticationEntryPoint(authEntryPoint)
    )
    .addFilterBefore(jwtAuthocantitationFilter, UsernamePasswordAuthenticationFilter.class)
    .authorizeHttpRequests(request -> request
        .requestMatchers(AUTHENTICATE, REGISTER,REFRESHTOKEN).permitAll()
        .anyRequest().authenticated()
    );

        return http.build();
    }
}