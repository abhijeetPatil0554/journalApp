package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.Services.weatherService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTest {

    @Autowired
    private RedisTemplate redisTemplate;

    @Autowired
    private weatherService weatherService;

    @Disabled
    @Test
    public void sendRedisEmail() {
//     redisTemplate.opsForValue().set("email","abhijeetrp711@gmail.com");
     Object mail = redisTemplate.opsForValue().get("salary");
    System.out.println(mail.toString());

    }

    @Disabled
    @Test
    public void weather(){
        weatherService.getWeather("Mumbai");
        System.out.println(weatherService.getWeather("Mumbai"));
    }

}
