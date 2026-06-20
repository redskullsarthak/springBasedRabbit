package com.WorldcupEmailSender.Controllers;

import com.WorldcupEmailSender.Services.ExternalApi.TeamsService;
import com.WorldcupEmailSender.models.DTOs.AddTeam;
import com.WorldcupEmailSender.models.entities.Teams;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/register/teams")
public class TeamRegistration {
    private final TeamsService teamsService;
    public TeamRegistration(TeamsService teamsService){
        this.teamsService=teamsService;
    }
    @PostMapping
    public ResponseEntity<String> registerTeam(@Valid @RequestBody AddTeam addTeam){
        if(addTeam == null) {
            return ResponseEntity.badRequest().body("Team data cannot be null");
        }
        Teams team= new Teams();
        team.setCode(addTeam.getCode());
        team.setName(addTeam.getName());
        team.setLogo_url(addTeam.getLogo_url());
        team.setId(addTeam.getTeamId());
        String result = teamsService.addTeams(team);
        if(result.equals("OK")) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body(result);
    }
}
