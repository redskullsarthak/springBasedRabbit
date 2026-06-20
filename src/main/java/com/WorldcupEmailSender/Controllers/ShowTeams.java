package com.WorldcupEmailSender.Controllers;

import com.WorldcupEmailSender.Services.InternalAPI.UserService;
import com.WorldcupEmailSender.models.entities.Teams;
import com.WorldcupEmailSender.models.entities.Users;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/tasks")
public class ShowTeams {
    private final UserService userService;
    public ShowTeams(UserService userService){
        this.userService=userService;
    }
    @GetMapping("/{userId}")
    public ResponseEntity<Set<Teams>> showTeams(@PathVariable Long userId){
        if(userId == null) {
            return ResponseEntity.badRequest().build();
        }
        Users user= userService.getUser(userId);
        if(user==null) {
            return ResponseEntity.notFound().build();
        }
        Set<Teams> teams = user.getTeams();
        if(teams == null) {
            teams = new HashSet<>();
        }
        return ResponseEntity.ok(teams);
    }
}
