package ru.gubarev.spring.RestPolicyService.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import ru.gubarev.spring.RestPolicyService.models.Uuser;

import java.time.ZonedDateTime;
import java.util.Date;

@Component
public class JWTUtil {

    @Value("${jwt_secret}")
    private String secret;

    public String generateToken(Uuser user) {
        Date expirationDate = Date.from(ZonedDateTime.now().plusMinutes(3600).toInstant());

        return JWT.create()
                .withSubject("User Details")
                .withClaim("user_id", user.getId())
                .withClaim("nickname", user.getNickname())
                .withClaim("email", user.getEmail())
                .withClaim("telephone", user.getTelephone())
                .withIssuedAt(new Date())
                .withExpiresAt(expirationDate)
                .withIssuer("gubarev&murianov")
                .sign(Algorithm.HMAC256(secret));

    }

    public String validateTokenAndRetrieveClaim(String token) {

        JWTVerifier verifier = JWT.require(Algorithm.HMAC256(secret))
                .withSubject("User Details")
                .withIssuer("gubarev&murianov")
                .build();

        DecodedJWT jwt = verifier.verify(token);

        return jwt.getClaim("nickname").asString();
    }

}
