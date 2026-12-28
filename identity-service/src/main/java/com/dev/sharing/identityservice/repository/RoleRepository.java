package com.dev.sharing.identityservice.repository;

import com.dev.sharing.identityservice.entity.Role;
import com.dev.sharing.identityservice.entity.enums.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
  Optional<Role> findByRoleName(RoleName roleName);
}
