package com.WorldcupEmailSender.Services.ExternalApi;

import com.WorldcupEmailSender.models.DAOS.WeatherDao;
import com.WorldcupEmailSender.models.entities.Weather;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WeatherService {
    private final WeatherDao weatherDao;
    public WeatherService(WeatherDao weatherDao){
        this.weatherDao = weatherDao;
    }
    @Transactional
    public void addWeatherList(List<Weather> weathers){
        weatherDao.saveAll(weathers);
    }
}
