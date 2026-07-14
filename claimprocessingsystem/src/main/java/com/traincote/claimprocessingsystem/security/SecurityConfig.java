package com.traincote.claimprocessingsystem.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;


@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService,
                                                         PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder);
        return authProvider;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http.csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/auth/register", "/auth/login").permitAll()
                        .requestMatchers("/policies", "/policies/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/claims").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/claims/*/assign/*").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/claims", "/claims/submit").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/claims/customer/**").hasRole("CUSTOMER")

                        .requestMatchers(HttpMethod.GET, "/claims/officer/**").hasRole("CLAIMS_OFFICER")
                        .requestMatchers(HttpMethod.PUT, "/claims/**").hasRole("CLAIMS_OFFICER")

                        .requestMatchers("/admin/customers", "/admin/customers/**").hasRole("ADMIN")

                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
