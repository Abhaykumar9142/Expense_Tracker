package com.Abhay.ChaiDemo.Repo;

import com.Abhay.ChaiDemo.Entity.User;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface UserRepo extends JpaRepository<User,Long>{

    @Override
    Page <User> findAll( Pageable pageable);
    Optional<User> findByEmail(String Email);

    String Email(String email);
}
