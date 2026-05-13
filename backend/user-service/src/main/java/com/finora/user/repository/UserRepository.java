package com.finora.user.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.finora.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    
}
