package com.Abhay.ChaiDemo.Security;

import com.Abhay.ChaiDemo.Entity.User;
import com.Abhay.ChaiDemo.Exception.UserNotFoundException;
import com.Abhay.ChaiDemo.Repo.UserRepo;
import jakarta.validation.constraints.Email;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;
  @Override
  public UserDetails loadUserByUsername(String email) throws UserNotFoundException{
      User user=userRepo.findByEmail(email)
              .orElseThrow(()-> new UserNotFoundException("User Not found with email : "+email));

      return org.springframework.security.core.userdetails.User.builder()
              .username(user.getEmail())
              .password(user.getPassword())
              .roles(user.getRole().name())
              .build();
  }

}
