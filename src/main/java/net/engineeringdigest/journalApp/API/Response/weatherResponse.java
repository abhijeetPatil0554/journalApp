package net.engineeringdigest.journalApp.API.Response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter

public class weatherResponse{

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
