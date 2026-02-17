package wingbank.com.mbankingapi.security;


import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
    private final JwtConverterConfig jwtConverterConfig;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)
            throws Exception{
        httpSecurity
                .cors(AbstractHttpConfigurer::disable)
                .csrf(AbstractHttpConfigurer::disable)
                // this for authentication and authorization
                .authorizeHttpRequests(
                        re->re.anyRequest()
                                .permitAll()
                                //.authenticated()
                );
//        // integrate with authorization server (keycloak)
        //httpSecurity.oauth2ResourceServer(jwt->jwt.jwt(Customizer.withDefaults()));
        httpSecurity.oauth2ResourceServer(jwt->jwt.jwt(
                convert->convert.jwtAuthenticationConverter(jwtConverterConfig))
        );
       return httpSecurity.build();
    }
}

