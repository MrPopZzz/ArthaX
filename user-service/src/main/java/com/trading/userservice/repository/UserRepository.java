package com.trading.userservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trading.userservice.entity.User;

public interface UserRepository extends JpaRepository<User, String> {

}
