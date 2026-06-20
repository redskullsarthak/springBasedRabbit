package com.WorldcupEmailSender.Utils;

import com.WorldcupEmailSender.models.DAOS.TeamsDao;
import com.WorldcupEmailSender.models.DTOs.AlertDto;
import com.WorldcupEmailSender.models.entities.Teams;
import com.WorldcupEmailSender.models.entities.Users;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class rmqConsumer {

    private final RabbitTemplate rabbitTemplate;
    private final TeamsDao teamsDao;

    public rmqConsumer(TeamsDao teamsDao , RabbitTemplate rabbitTemplate){
        this.teamsDao=teamsDao;
        this.rabbitTemplate=rabbitTemplate;
    }

    public static final String QUEUE_NAME = "rmq";

    @RabbitListener(queues = QUEUE_NAME)
    public void Consume(AlertDto alertDto){
        if(alertDto == null) {
            return;
        }
        Long homeTeamId=alertDto.getHomeTeam();
        Long awayTeamId=alertDto.getAwayTeam();
        
        if(homeTeamId == null || awayTeamId == null) {
            return;
        }
        
        var homeTeam = teamsDao.findById(homeTeamId).orElse(null);
        var awayTeam = teamsDao.findById(awayTeamId).orElse(null);

        if(homeTeam == null || awayTeam == null) {
            return;
        }

        Set<Users> mainSet = new HashSet<>();
        if(homeTeam.getUsers() != null) {
            mainSet.addAll(homeTeam.getUsers());
        }
        if(awayTeam.getUsers() != null) {
            mainSet.addAll(awayTeam.getUsers());
        }

        for(Users user: mainSet){
            if(user != null) {
                // send email for user
            }
        }
    }

}
