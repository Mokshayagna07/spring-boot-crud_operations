package com.sai.demo.basics.crud.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sai.demo.basics.crud.model.User;

public interface UserRepository extends JpaRepository<User,Long>{

}
