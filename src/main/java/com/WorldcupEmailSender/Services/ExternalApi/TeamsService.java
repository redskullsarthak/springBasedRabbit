package com.WorldcupEmailSender.Services.ExternalApi;

import com.WorldcupEmailSender.models.DAOS.TeamsDao;
import com.WorldcupEmailSender.models.entities.Teams;
import org.springframework.stereotype.Service;

@Service
public class TeamsService {
    private final TeamsDao teamsDao;
    public TeamsService(TeamsDao teamsDao){
        this.teamsDao=teamsDao;
    }
    public String addTeams(Teams team){
       if(team == null) {
           return "Team object cannot be null";
       }
       if(team.getId() == null) {
           return "Team ID cannot be null";
       }
       if(!teamsDao.existsById(team.getId())) {
           teamsDao.save(team);
           return "OK";
       }
       else return "Team Exists";
    }
}
