package co.istad.ite_database.security;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

//    @Bean
//    public SecurityFilterChain configureApiSecurity(HttpSecurity http){
//
//        //1. CSRF Token -> Disable
//        http.csrf(AbstractHttpConfigurer::disable);
//
//        //2. Disable form login
//        http.formLogin(AbstractHttpConfigurer::disable);
//
//        //3. security Mechanism -Http Basic Authentication
//        http.httpBasic(Customizer.withDefaults());
//
//        //4. set  Rest API to stateless
//        http.sessionManagement(session -> session.sessionCreationPolicy(
//                SessionCreationPolicy.STATELESS));
//
//        //5. Configure endpoint
//        http.authorizeHttpRequests(endpoints -> endpoints.
//                requestMatchers("/api/v1/files/**").permitAll()
//                        .anyRequest().authenticated()
//                );
//        return http.build();
//    }



    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverterForKeycloak() {
        Converter<Jwt, Collection<GrantedAuthority>> jwtGrantedAuthoritiesConverter = jwt -> {
            Map<String, Collection<String>> realmAccess = jwt.getClaim("realm_access");
            Collection<String> roles = realmAccess.get("roles");
            return roles.stream()
                    .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                    .collect(Collectors.toList());
        };

        var jwtAuthenticationConverter = new JwtAuthenticationConverter();
        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(jwtGrantedAuthoritiesConverter);

        return jwtAuthenticationConverter;
    }

    @Bean
    public SecurityFilterChain config(HttpSecurity http){
        //1
        http.csrf(AbstractHttpConfigurer::disable);
        //2
        http.formLogin(AbstractHttpConfigurer::disable);
        //3
//        http.httpBasic(Customizer.withDefaults());
        http.oauth2ResourceServer(oauth2 -> oauth2.
                jwt(Customizer.withDefaults()));
        //4
        http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        //5.
        http.authorizeHttpRequests(endpoint-> endpoint
                .requestMatchers("/api/v1/files/**")
                .permitAll()
                .requestMatchers("/api/v1/auth/register").permitAll()
                .anyRequest().authenticated());


        return http.build();
    }

}
