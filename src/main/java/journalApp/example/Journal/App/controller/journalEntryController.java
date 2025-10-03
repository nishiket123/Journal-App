package journalApp.example.Journal.App.controller;

import journalApp.example.Journal.App.entity.journalEntry;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;

@RestController
@RequestMapping("/journal")
public class journalEntryController {

    private Map<Long,journalEntry> journalEntries=new HashMap<>();

    @GetMapping("/getAll")
    public List<journalEntry> getAll(){
       return new ArrayList<>(journalEntries.values());
    }
    @PostMapping("journalEntry")
    public boolean createEntry(@RequestBody  journalEntry myEntry){
        journalEntries.put(myEntry.getId(),myEntry);
        return true;
    }
    @GetMapping("id/{myId}")
    public journalEntry getJournalById(@PathVariable Long myId){
       return journalEntries.get(myId);
    }

    @DeleteMapping("myId/{myId}")
    public journalEntry deleteJournalEntry(@PathVariable Long myId){
      return  journalEntries.remove(myId);
    }
    @PutMapping("id/{id}")
    public journalEntry updateJournalEntry(@PathVariable Long id,@RequestBody journalEntry myEntry){
        return journalEntries.put(id,myEntry);
    }
}
