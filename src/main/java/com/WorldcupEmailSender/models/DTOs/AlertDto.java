package com.WorldcupEmailSender.models.DTOs;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AlertDto {
    public AlertDto(){}
    @NotBlank(message = "Alert type cannot be blank")
    private String type;
    @NotNull(message = "Home team ID cannot be null")
    private Long homeTeam;
    @NotNull(message = "Away team ID cannot be null")
    private Long awayTeam;
    @NotBlank(message = "Message cannot be blank")
    private String message;
    
    // Explicit getters and setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Long getHomeTeam() { return homeTeam; }
    public void setHomeTeam(Long homeTeam) { this.homeTeam = homeTeam; }
    
    public Long getAwayTeam() { return awayTeam; }
    public void setAwayTeam(Long awayTeam) { this.awayTeam = awayTeam; }
    
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
