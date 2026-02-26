package io.reflectoring.frist.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import io.reflectoring.frist.Entity.Users;

public interface UserRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByEmail(String email);
}