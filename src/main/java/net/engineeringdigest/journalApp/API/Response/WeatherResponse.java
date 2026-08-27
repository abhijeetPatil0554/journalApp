package net.engineeringdigest.journalApp.API.Response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;

@Getter
@Setter
@Component
public class WeatherResponse {

    public Current current;

    @Setter
    @Getter
    public class Current{
        private int temperature;

        @JsonProperty("weather_descriptions")
        public List<String> weatherDescriptions;
        public int feelslike;
    }

}
