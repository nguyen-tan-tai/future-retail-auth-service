package com.futureretail.models.repositories;

import com.futureretail.models.entites.UserPermission;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserPermissionRepository extends JpaRepository<UserPermission, Long> {
    Optional<UserPermission> findByName(String name);
}
