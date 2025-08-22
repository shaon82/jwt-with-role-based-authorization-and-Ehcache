package com.shaon.e_commerce.repository;

import com.shaon.e_commerce.model.Users;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepository extends JpaRepository<Users,Long> {


    @EntityGraph(attributePaths = "roles")
    Optional<Users> findByUsername(String username);
}
