package rest.api.example.security;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.stereotype.Component;
import rest.api.example.auth.jwt.JWTService;
import rest.api.example.security.filters.AuthenticationFilter;

@Component
public class HttpConfigurer extends AbstractHttpConfigurer<HttpConfigurer, HttpSecurity> {

    private final JWTService jwtService;
    private final AuthenticationConfiguration authenticationConfiguration;

    public HttpConfigurer(JWTService jwtService, AuthenticationConfiguration authenticationConfiguration) {
        this.jwtService = jwtService;
        this.authenticationConfiguration = authenticationConfiguration;
    }

    @Override
    public void configure(HttpSecurity http) {
        try {
            AuthenticationManager authenticationManager = authenticationConfiguration.getAuthenticationManager();
            AuthenticationFilter filter = new AuthenticationFilter(authenticationManager, jwtService);
            http.addFilter(filter);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to obtain AuthenticationManager", e);
        }
    }

}
