package com.bansal.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bansal.entity.Person;

public interface PersonRepo extends JpaRepository<Person,Integer>{

}
