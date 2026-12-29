package rest.api.example.shared;

import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import rest.api.example.auth.jwt.JWTService;
import rest.api.example.security.HttpConfigurer;
import rest.api.example.user.services.UserService;

public class BaseControllerTest {
    @MockitoBean
    protected JWTService jwtService;
    @MockitoBean
    protected UserService userService;
    @MockitoBean
    protected PasswordEncoder passwordEncoder;
    @MockitoBean
    protected UserDetailsService userDetailsService;
    @MockitoBean
    protected HttpConfigurer customHttpConfigurer;
}
