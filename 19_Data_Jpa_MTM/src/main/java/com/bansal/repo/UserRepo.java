package com.bansal.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bansal.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{

}
