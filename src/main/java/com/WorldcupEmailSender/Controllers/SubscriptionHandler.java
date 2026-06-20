package com.WorldcupEmailSender.Controllers;

import com.WorldcupEmailSender.Services.ExternalApi.SubscriptionService;
import com.WorldcupEmailSender.models.DAOS.TeamsDao;
import com.WorldcupEmailSender.models.DAOS.UsersDao;
import com.WorldcupEmailSender.models.entities.Teams;
import com.WorldcupEmailSender.models.entities.Users;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

// handles subscription to teams
@RestController
@RequestMapping("/api/handleSubscription")
public class SubscriptionHandler {
    private final UsersDao  usersDao;
    private final TeamsDao teamsDao;
    private final SubscriptionService subscriptionService;
    public SubscriptionHandler(UsersDao usersDao,TeamsDao teamsDao,SubscriptionService subscriptionService){
        this.usersDao=usersDao;
        this.teamsDao=teamsDao;
        this.subscriptionService=subscriptionService;
    }
    @PostMapping("/{userid}/{teamid}")
    public ResponseEntity<String> addSubscription(@PathVariable Long userid, @PathVariable Long teamid){
        if(userid == null || teamid == null) {
            return ResponseEntity.badRequest().body("User ID and Team ID cannot be null");
        }
        Optional<Users> user = usersDao.findById(userid);
        Optional<Teams> teams=teamsDao.findById(teamid);
        String result = subscriptionService.updateSubscription(user,teams);
        if(result.equals("DONE")) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).body(result);
    }
//    @DeleteMapping("/{userid}/{teamid}")  at the end when there is time
//    public String removeSubscription)
}
