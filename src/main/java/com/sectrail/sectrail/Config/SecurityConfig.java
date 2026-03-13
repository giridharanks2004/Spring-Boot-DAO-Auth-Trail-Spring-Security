package com.sectrail.sectrail.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    SecurityFilterChain basicAuth(HttpSecurity http)throws Exception{
        http
        .csrf((csrf) -> {
            csrf.disable();
        })
        .authorizeRequests((auth) -> {
            auth.requestMatchers("/api/users/**")
            .permitAll()
            .requestMatchers("/api/register")
            .permitAll()
            .anyRequest()
            .authenticated();
        })
        .httpBasic(Customizer.withDefaults());

        return http.build();

    }


    @Bean
    PasswordEncoder passwordEncoder(){
      return  new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(UserDetailsService userDetailsService){
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        return new ProviderManager(daoAuthenticationProvider);
    }
}
