package com.dxers.web_server_multiplexing.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dxers.web_server_multiplexing.entity.UserEntity;


@Repository
public interface UserRepository extends JpaRepository<UserEntity, String> {
    
    boolean existsByUserEmail(String userEmail);

    UserEntity findByUserEmail(String userEmail);

}
