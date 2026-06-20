package com.WorldcupEmailSender.models.DAOS;

import com.WorldcupEmailSender.models.entities.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeatherDao extends JpaRepository<Weather,Long> {
}
