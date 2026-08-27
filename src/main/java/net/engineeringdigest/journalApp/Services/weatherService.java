package net.engineeringdigest.journalApp.Services;

import lombok.Getter;
import lombok.Setter;
import net.engineeringdigest.journalApp.API.Response.WeatherResponse;

import net.engineeringdigest.journalApp.Cache.AppCache;
import net.engineeringdigest.journalApp.constants.Placeholders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@Getter
@Setter
public class weatherService {
    @Value("${weather.api.key}")
    private String apiKey;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

    @Autowired
    private RedisService redisService;

    public WeatherResponse getWeather(String city){
        String redisKey = "weather_of_" + city;
    WeatherResponse weatherResponse= redisService.get(redisKey, WeatherResponse.class);
    if(weatherResponse!=null){
        return weatherResponse;
    }else{
         String finalAPI=appCache.APP_CACHE.get(AppCache.keys.weather_api.toString()).replace(Placeholders.API_KEY,apiKey).replace(Placeholders.CITY,city);
         ResponseEntity<WeatherResponse> response=restTemplate.exchange(finalAPI, HttpMethod.GET,null, WeatherResponse.class);
         WeatherResponse body=response.getBody();
        if(body!=null){
            redisService.set(redisKey, body,300L);
         }
         return body;
     }

    }
}
