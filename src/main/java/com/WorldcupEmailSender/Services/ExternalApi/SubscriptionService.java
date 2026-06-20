package com.WorldcupEmailSender.Services.ExternalApi;

import com.WorldcupEmailSender.models.DAOS.TeamsDao;
import com.WorldcupEmailSender.models.DAOS.UsersDao;
import com.WorldcupEmailSender.models.entities.Teams;
import com.WorldcupEmailSender.models.entities.Users;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SubscriptionService {
    private final UsersDao usersDao;
    private final TeamsDao teamsDao;
    public SubscriptionService(UsersDao usersDao,TeamsDao teamsDao){
        this.usersDao=usersDao;
        this.teamsDao=teamsDao;
    }
    // to be called when Subscriptions are made for users
    public String updateSubscription(Optional<Users> Ousers, Optional<Teams> Oteam){
        if(Ousers == null || Oteam == null) {
            return "Optional objects cannot be null";
        }
        if(Ousers.isEmpty() || Oteam.isEmpty()) {
            return "User or Team Objects are Empty";
        }
        Users users=Ousers.get();
        Teams team=Oteam.get();
        
        if(users == null || team == null) {
            return "User or Team cannot be null";
        }
        
        if (users.getTeams().contains(team)) {
            return "SUBSCRIPTION EXIST";
        }
        users.getTeams().add(team);
        usersDao.save(users);
        return "DONE";
    }

}
