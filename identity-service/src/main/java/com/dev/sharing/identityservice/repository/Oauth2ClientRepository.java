package com.dev.sharing.identityservice.repository;

import com.dev.sharing.identityservice.entity.Oauth2Client;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Oauth2ClientRepository extends JpaRepository<Oauth2Client, Long> {

  Optional<Oauth2Client> findByIdAndActiveTrue(Long id);

  Optional<Oauth2Client> findByClientIdAndActiveTrue(String clientId);

  Optional<Oauth2Client> findByClientId(String clientId);
}
