package br.com.urbanreport.service;

import br.com.urbanreport.model.Role;
import br.com.urbanreport.model.User;
import com.nimbusds.jose.jwk.source.ImmutableSecret;
import org.junit.jupiter.api.Test;
import org.springframework.security.oauth2.jwt.*;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TokenServiceTest {
    private final SecretKey key = new SecretKeySpec(
            "chave-de-teste-com-pelo-menos-32-bytes!!".getBytes(StandardCharsets.UTF_8), "HmacSHA256");
    private final JwtEncoder encoder = new NimbusJwtEncoder(new ImmutableSecret<>(key));
    private final JwtDecoder decoder = NimbusJwtDecoder.withSecretKey(key).build();
    private final TokenService tokenService = new TokenService(encoder, 60);

    @Test
    void generateTokenShouldContainEmailAndRole() {

        User user = new User("Ana", "ana@teste.com", "hash", Role.CITIZEN);


        String token = tokenService.generateToken(user);
        Jwt decoded = decoder.decode(token);


        assertEquals("ana@teste.com", decoded.getSubject());
        assertEquals("CITIZEN", decoded.getClaimAsString("role"));
    }

}
