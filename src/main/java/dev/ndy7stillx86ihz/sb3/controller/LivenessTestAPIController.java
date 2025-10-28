package dev.ndy7stillx86ihz.sb3.controller;

import dev.ndy7stillx86ihz.sb3.model.PingResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import dev.ndy7stillx86ihz.sb3.model.WhoAmIResponse;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/test")
class LivenessTestAPIController {

    @SecurityRequirements()
    @GetMapping("/ping")
    public Mono<PingResponse> ping() {
        return Mono.just(new PingResponse("OK"));
    }

    @Operation(description = "decodes the JWT")
    @GetMapping("/whoami")
    public Mono<WhoAmIResponse> whoami(@AuthenticationPrincipal Jwt jwt) {
        try {
            return Mono.just(WhoAmIResponse.fromJwt(jwt));
        } catch (NullPointerException e) {
            return Mono.error(e);
        }
    }
}
