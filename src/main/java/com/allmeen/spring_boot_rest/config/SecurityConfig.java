package com.allmeen.spring_boot_rest.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {


    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public AuthenticationProvider authProvider(){
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return provider;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws  Exception{

        http.csrf(customizer-> customizer.disable()); //  as you are using stateless http you need to disable the csrf default setting because the spring enables by default and you get the login page and can only access with the token

        http.authorizeHttpRequests(request-> request
                .anyRequest().authenticated()); // Requires authentication for every request to the application.Meaning:anyRequest() → applies to all URLs authenticated() → user must be logged in
        // http.formLogin(Customizer.withDefaults()); // to get the default login form

        http.httpBasic(Customizer.withDefaults()); //Enabling HTTP Basic with defaults allows authentication using the basic scheme

        http.sessionManagement(session-> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // this will make the https request stateless means for every request the session id will change

        return http.build();
    }
}
