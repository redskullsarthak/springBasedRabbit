package com.WorldcupEmailSender.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Weather {
    @Id
    @Getter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    @Getter
    @Setter
    private String city;

    @Column(nullable = false, precision = 5, scale = 2)
    @Getter
    @Setter
    private BigDecimal temperature;

    @Column(name = "condition_text", length = 50)
    @Getter
    @Setter
    private String conditionText;

    @Column(name = "fetched_at", updatable = false)
    @Getter
    @Setter
    private LocalDateTime fetchedAt = LocalDateTime.now();

    public Weather() {}

}
