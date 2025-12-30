package com.example.security.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.security.entity.MyUser;

@Repository
public interface UserRepository extends JpaRepository<MyUser, Long>{
    public Optional<MyUser> findByUsername(String username);
}
