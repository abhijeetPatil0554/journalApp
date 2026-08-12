package net.engineeringdigest.journalApp.Services;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.Entity.JournalEntry;
import net.engineeringdigest.journalApp.Entity.User;
import net.engineeringdigest.journalApp.Repository.JournalEntryRepo;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class JournalEntryService {

    @Autowired
    private JournalEntryRepo journalEntryRepo;

    @Autowired
    private UserService userService;

   @Transactional
   public void saveEntry(JournalEntry journalEntry, String userName){
         try {
             User user =userService.findByUserName(userName);
             journalEntry.setDate(LocalDateTime.now());
             JournalEntry saved= journalEntryRepo.save(journalEntry);
             user.getJournalEntries().add(saved);
             userService.saveUser(user);
         } catch (Exception e) {

                throw  new RuntimeException("An error occurred while saving entry",e);
         }
    }

    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepo.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepo.findAll();
    }

    public Optional<JournalEntry> getEntryById(ObjectId myId){
      return journalEntryRepo.findById(myId);
    }

    @Transactional
    public boolean deleteEntryById(ObjectId myId, String userName){
       boolean removed=false;
        try {
            User user = userService.findByUserName(userName);
             removed = user.getJournalEntries().removeIf(x -> x.getId().equals(myId));
            if (removed) {
                userService.saveUser(user);
                journalEntryRepo.deleteById(myId);
            }
        }catch (Exception e){
            System.out.println(e);
            throw  new RuntimeException("Entry Not Found",e);
        }
        return removed;
    }


}
