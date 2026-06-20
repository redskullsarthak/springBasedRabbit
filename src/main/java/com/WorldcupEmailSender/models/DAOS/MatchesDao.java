package com.WorldcupEmailSender.models.DAOS;

import com.WorldcupEmailSender.models.entities.Matches;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchesDao extends JpaRepository<Matches,Long> {
    List<Matches> findByStatus(String status);
    @Query("SELECT m FROM Matches m WHERE m.homeTeam.id = :teamId OR m.awayTeam.id = :teamId")
    List<Matches> findAllMatchesByTeamId(@Param("teamId") Long teamId);
}
