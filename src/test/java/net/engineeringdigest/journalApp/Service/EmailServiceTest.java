package net.engineeringdigest.journalApp.Service;

import net.engineeringdigest.journalApp.Scheduler.userScheduler;
import net.engineeringdigest.journalApp.Services.EmailService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
@Disabled
@SpringBootTest
public class EmailServiceTest {
    @Autowired
   private EmailService emailService;
    @Test
    public void sendEmail() {
        emailService.sendEmail("prajaktasavant2@gmail.com",
                "Testing mail sender",
                "Hii");
    }

   @Autowired
    private userScheduler userScheduler;

    @Test
    public void fetchUsersAndSendSaMail(){
        userScheduler.fetchUsersAndSendSaMail();
    }
}
