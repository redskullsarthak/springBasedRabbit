package com.WorldcupEmailSender.Controllers;

import com.WorldcupEmailSender.Services.InternalAPI.UserService;
import com.WorldcupEmailSender.Utils.JwtService;
import com.WorldcupEmailSender.models.DTOs.UserRequestDto;
import com.WorldcupEmailSender.models.DTOs.loginDto;
import com.WorldcupEmailSender.models.entities.Users;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("")
public class UserRegistration {
    private final UserService userService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public UserRegistration(UserService userService, JwtService jwtService, PasswordEncoder passwordEncoder){
        this.userService=userService;
        this.jwtService=jwtService;
        this.passwordEncoder = passwordEncoder;
    }
    @PostMapping("/signUp")
    public ResponseEntity<String> registerUser(@Valid @RequestBody UserRequestDto userRequestDto){
        Users users = new Users();
        users.setEmail(userRequestDto.getEmail());
        users.setName(userRequestDto.getName());
        users.setRole(userRequestDto.getRole());
        users.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        String result = userService.addUser(users);
        if (result.equals("ADDED USER")) {
            return ResponseEntity.ok(jwtService.generateToken(users.getName()));
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body(result);
    }
    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@Valid @RequestBody loginDto loginDto){
         Users user = userService.getUserByName(loginDto.getUsername());
         if(user != null && passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
             return ResponseEntity.ok(jwtService.generateToken(user.getName()));
         }
         return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials");
    }

}
