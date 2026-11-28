package com.Abhay.ChaiDemo.Controller;

import com.Abhay.ChaiDemo.Module.CreateUserDto;
import com.Abhay.ChaiDemo.Module.LoginDto;
import com.Abhay.ChaiDemo.Module.LoginResponseDto;
import com.Abhay.ChaiDemo.Module.RegisterUserResponseDto;
import com.Abhay.ChaiDemo.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
private final AuthService authService;

    @PostMapping("/register")
public ResponseEntity<RegisterUserResponseDto> registerUser(@RequestBody CreateUserDto createUserDto){
return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(createUserDto));
    }

    @PostMapping("/login")
public ResponseEntity<LoginResponseDto> login(@RequestBody LoginDto loginDto){
return ResponseEntity.status(HttpStatus.OK).body(authService.login(loginDto));
}

}
