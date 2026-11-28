package com.Abhay.ChaiDemo.Service;
import com.Abhay.ChaiDemo.Security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import com.Abhay.ChaiDemo.Entity.Role;
import com.Abhay.ChaiDemo.Entity.User;
import com.Abhay.ChaiDemo.Module.*;
import com.Abhay.ChaiDemo.Repo.UserRepo;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@AllArgsConstructor
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final UserRepo userRepo;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public RegisterUserResponseDto registerUser(CreateUserDto createUserDto){
        User user=new User();
        user.setEmail(createUserDto.getEmail());
        user.setName(createUserDto.getName());
        user.setPassword(passwordEncoder.encode(createUserDto.getPassword()));
        user.setRole(Role.USER);

       User savedUser= userRepo.save(user);

       return new RegisterUserResponseDto(savedUser.getName(),savedUser.getUserId());
    }

    public LoginResponseDto login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())

        );
        String jwtToken = jwtService.generateJwtToken((UserDetails) Objects.requireNonNull(authentication.getPrincipal()));

   return new LoginResponseDto(jwtToken);
    }
    }

