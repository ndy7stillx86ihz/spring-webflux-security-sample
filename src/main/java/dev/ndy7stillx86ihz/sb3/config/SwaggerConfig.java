package dev.ndy7stillx86ihz.sb3.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
class SwaggerConfig {
    @Value("${spring.application.version}")
    private String apiVersion;

    @Bean
    public OpenAPI identityGatewayOpenAPI() {
        return new OpenAPI()
              .info(new Info()
                    .title("Security Test")
                    .version(apiVersion))
              .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
              .components(new Components()
                    .addSecuritySchemes("bearerAuth",
                          new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Request an AccessToken in the IDP and copy paste it in the field below"))
              );
    }
}
