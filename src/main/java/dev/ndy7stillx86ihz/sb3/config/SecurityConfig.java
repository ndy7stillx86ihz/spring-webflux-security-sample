package dev.ndy7stillx86ihz.sb3.config;

import com.nimbusds.jose.JOSEObjectType;
import com.nimbusds.jose.proc.DefaultJOSEObjectTypeVerifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.oauth2.jwt.NimbusReactiveJwtDecoder;
import org.springframework.security.oauth2.jwt.ReactiveJwtDecoder;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
public class SecurityConfig {

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String issuerUri;

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
              .authorizeExchange(auth -> auth
                    .pathMatchers(
                          "/swagger-ui.html",
                          "/swagger-ui/**",
                          "/v3/api-docs/**",
                          "/webjars/**",
                          "/swagger-resources/**",
                          "/favicon.ico"
                    ).permitAll()
                    .pathMatchers("/test/ping")
                    .permitAll()
                    .anyExchange().authenticated()
              )
              .oauth2ResourceServer(oauth2 -> oauth2
                          .jwt(jwt ->
                                      jwt.jwtDecoder(
                                            // TODO:
                                            //    change between atJwtHeaderTypeDecoder if 'at+jwt'
                                            //    is the type of the header of the issued JWT token
                                            //    of the authorization Server
                                            commonJwtDecoder() /*atJwtHeaderTypeDecoder()*/
                                      )
                          )
              )
              .build();
    }

    @Bean
    public ReactiveJwtDecoder atJwtHeaderTypeDecoder() {
        return NimbusReactiveJwtDecoder.withIssuerLocation(issuerUri)
              .jwtProcessorCustomizer(customizer -> {
                  customizer.setJWSTypeVerifier(
                        new DefaultJOSEObjectTypeVerifier<>(
                              new JOSEObjectType("at+jwt")));
              }).build();
    }

    @Bean
    public ReactiveJwtDecoder commonJwtDecoder() {
        return NimbusReactiveJwtDecoder.withIssuerLocation(issuerUri).build();
    }
}
