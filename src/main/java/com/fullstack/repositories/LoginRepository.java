package com.fullstack.repositories;

import com.fullstack.Entities.Login;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginRepository extends JpaRepository<Login, Long> {

    boolean existsByUsername(String username);
}
