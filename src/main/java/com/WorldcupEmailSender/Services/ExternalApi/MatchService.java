package com.WorldcupEmailSender.Services.ExternalApi;

import com.WorldcupEmailSender.models.DAOS.MatchesDao;
import com.WorldcupEmailSender.models.entities.Matches;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchService {
    private final MatchesDao matchesDao;
    public MatchService(MatchesDao matchesDao){
        this.matchesDao = matchesDao;
    }
    @Transactional
    public void addMatchesList(List<Matches> matches){
        matchesDao.saveAll(matches);
    }
}
