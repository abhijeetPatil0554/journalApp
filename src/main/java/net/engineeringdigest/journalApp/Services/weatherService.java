package net.engineeringdigest.journalApp.Services;

import lombok.Getter;
import lombok.Setter;
import net.engineeringdigest.journalApp.API.Response.weatherResponse;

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

    public weatherResponse getWeather(String city){
    String finalAPI=appCache.APP_CACHE.get(AppCache.keys.weather_api.toString()).replace(Placeholders.CITY,city).replace(Placeholders.API_KEY,apiKey);
    ResponseEntity<weatherResponse> response=restTemplate.exchange(finalAPI, HttpMethod.GET,null, weatherResponse.class);
    weatherResponse body=response.getBody();
    return body;
    }
}
