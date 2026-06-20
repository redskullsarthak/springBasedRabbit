package com.WorldcupEmailSender.models.DTOs;

import lombok.Getter;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;

@Getter
@Setter
public class loginDto {
    public loginDto(){};
    @NotBlank(message = "Password cannot be blank")
    public String password;
    @NotBlank(message = "Username cannot be blank")
    public String username;
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
}
