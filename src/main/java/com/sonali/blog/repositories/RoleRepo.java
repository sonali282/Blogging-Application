package com.sonali.blog.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sonali.blog.entities.Role;

public interface RoleRepo extends JpaRepository<Role, Integer>{

}
