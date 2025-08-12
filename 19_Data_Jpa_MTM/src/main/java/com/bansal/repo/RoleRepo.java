package com.bansal.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bansal.entity.Role;

public interface RoleRepo extends JpaRepository<Role, Integer> {

}
