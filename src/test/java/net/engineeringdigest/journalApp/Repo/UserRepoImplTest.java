package net.engineeringdigest.journalApp.Repo;

import net.engineeringdigest.journalApp.Repository.UserRepoImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Disabled
@SpringBootTest
public class UserRepoImplTest {
    @Autowired
    private UserRepoImpl userRepoImpl;

  @Test
    public void testUserRepoImplTest(){
      Assertions.assertNotNull(userRepoImpl.getUsersForSA());

  }
}
