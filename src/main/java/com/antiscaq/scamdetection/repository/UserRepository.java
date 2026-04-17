package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.common.enums.Role;
import com.antiscaq.scamdetection.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    boolean existsByUsername(String userName);
    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String userName);
    List<User> findAllByRole(Role role);

    long count();
}
