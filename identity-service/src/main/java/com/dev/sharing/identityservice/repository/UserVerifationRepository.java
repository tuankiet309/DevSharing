package com.dev.sharing.identityservice.repository;

import com.dev.sharing.identityservice.entity.UserVerification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserVerifationRepository extends JpaRepository<UserVerification,Long> {

}
