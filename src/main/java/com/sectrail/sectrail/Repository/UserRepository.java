package com.sectrail.sectrail.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sectrail.sectrail.Model.UserEntity;

@Repository
public interface UserRepository extends JpaRepository<UserEntity,UUID> {
    Optional<UserEntity> findByUsername(String username);
}
