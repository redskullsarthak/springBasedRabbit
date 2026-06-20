package com.WorldcupEmailSender.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
public class Matches {
    @Id
    @Getter
    @Setter
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "home_team_id", nullable = false)
    @Setter
    @Getter
    private Teams homeTeam;

    @ManyToOne(fetch = FetchType.LAZY)
    @Setter
    @Getter
    @JoinColumn(name = "away_team_id", nullable = false)
    private Teams awayTeam;

    @Column(name = "match_date", nullable = false)
    @Setter
    @Getter
    private LocalDateTime matchDate;

    @Column(nullable = false, length = 20)
    @Setter
    @Getter
    private String status;

    @Column(name = "home_score")
    @Setter
    @Getter
    private Integer homeScore = 0;

    @Column(name = "away_score")
    @Setter
    @Getter
    private Integer awayScore = 0;

    public Matches(){}
}
