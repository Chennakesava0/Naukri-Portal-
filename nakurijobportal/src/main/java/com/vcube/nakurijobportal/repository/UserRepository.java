package com.vcube.nakurijobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.nakurijobportal.model.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{

}
