package com.WorldcupEmailSender.models.DTOs;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddTeam {
    @NotNull(message = "Team ID cannot be null")
    private Long teamId;
    @NotBlank(message = "Code cannot be blank")
    private String code;
    @NotBlank(message = "Logo URL cannot be blank")
    private String logo_url;
    @NotBlank(message = "Name cannot be blank")
    private String Name;
    
    public AddTeam(){};
    
    // Explicit getters and setters
    public Long getTeamId() { return teamId; }
    public void setTeamId(Long teamId) { this.teamId = teamId; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getLogo_url() { return logo_url; }
    public void setLogo_url(String logo_url) { this.logo_url = logo_url; }
    
    public String getName() { return Name; }
    public void setName(String Name) { this.Name = Name; }
}
