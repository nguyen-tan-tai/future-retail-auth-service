package com.futureretail.models.repositories;

import com.futureretail.models.entites.UserIdentity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserIdentityRepository extends JpaRepository<UserIdentity, Long> {
    Optional<UserIdentity> findByProviderAndSubject(String provider, String subject);
}
