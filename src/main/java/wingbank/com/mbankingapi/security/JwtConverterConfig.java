package wingbank.com.mbankingapi.security;

import jakarta.persistence.Convert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class JwtConverterConfig implements Converter<Jwt, AbstractAuthenticationToken>{
    private static final Logger log = LoggerFactory.getLogger(JwtConverterConfig.class);
    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        //
        Collection<GrantedAuthority> roles = new HashSet<>(extractRoles(jwt));
        return new JwtAuthenticationToken(jwt,roles, null);
    }
    private Collection<? extends GrantedAuthority> extractRoles(Jwt jwt){
        Map<String, Object> resourceAccess;
        Map<String, Object> realmAccess;
        List<String> roles;
        //
        resourceAccess = jwt.getClaim("resource_access");
        realmAccess = (Map<String, Object>) resourceAccess.get("springboot");
        roles = (List<String>) realmAccess.get("roles");
        log.info("ROLES: {}", roles);// will log (print out on the console)
        return roles.stream()
                .map(role->new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toSet());
    }
}