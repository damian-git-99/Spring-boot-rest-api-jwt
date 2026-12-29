package rest.api.example.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

import rest.api.example.auth.jwt.JWTService;
import rest.api.example.security.filters.AuthenticationFilter;
import rest.api.example.security.filters.JWTAuthorizationFilter;

@Configuration
@EnableWebSecurity
public class SpringSecurityConfig {

    private final JWTService jwtService;
    private final HttpConfigurer httpConfigurer;

    @Autowired
    public SpringSecurityConfig(JWTService jwtService
            , HttpConfigurer httpConfigurer) {
        this.jwtService = jwtService;
        this.httpConfigurer = httpConfigurer;
    }

    @Bean
    protected SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable());
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.POST, "/api/1.0/auth").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/1.0/users").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/1.0/users").authenticated()
                .requestMatchers("/api/**").hasRole("USER")
                .anyRequest().permitAll());
        http.with(httpConfigurer, configurer -> { });
        http.addFilterBefore(new JWTAuthorizationFilter(jwtService), AuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public AuthenticationManager authManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}
