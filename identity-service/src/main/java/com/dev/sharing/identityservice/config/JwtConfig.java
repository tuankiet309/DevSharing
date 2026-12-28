package com.dev.sharing.identityservice.config;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import java.io.IOException;
import java.io.InputStream;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.security.converter.RsaKeyConverters;

@Configuration
@Slf4j
public class JwtConfig {

  // Keys are generated once with scripts/generate-jwt-keys.sh, so tokens survive restarts
  @Bean
  public JWKSource<SecurityContext> jwkSource(
      @Value("${jwt.private-key-location}") Resource privateKeyLocation,
      @Value("${jwt.public-key-location}") Resource publicKeyLocation
  ) throws IOException, JOSEException {
    RSAPrivateKey privateKey;
    try (InputStream inputStream = privateKeyLocation.getInputStream()) {
      privateKey = RsaKeyConverters.pkcs8().convert(inputStream);
    }

    RSAPublicKey publicKey;
    try (InputStream inputStream = publicKeyLocation.getInputStream()) {
      publicKey = RsaKeyConverters.x509().convert(inputStream);
    }

    // a thumbprint key ID is derived from the key itself: same key, same kid, across restarts
    RSAKey rsaKey = new RSAKey.Builder(publicKey)
        .privateKey(privateKey)
        .keyIDFromThumbprint()
        .build();
    log.info("[jwkSource] Loaded JWT signing key with kid [{}]", rsaKey.getKeyID());

    return new ImmutableJWKSet<>(new JWKSet(rsaKey));
  }
}
