package dev.ndy7stillx86ihz.sb3.model;

import java.util.Map;

import org.springframework.security.oauth2.jwt.Jwt;

import lombok.Getter;

@Getter
public class WhoAmIResponse {
    private Map<String, Object> claims;
    private String issuer;
    private String subject;

    public static WhoAmIResponse fromJwt(Jwt jwt) throws NullPointerException {
        WhoAmIResponse response = new WhoAmIResponse();

        response.claims = jwt.getClaims();
        response.issuer = jwt.getIssuer().toString();
        response.subject = jwt.getSubject();

        return response;
    }
}
