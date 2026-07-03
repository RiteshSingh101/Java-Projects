package net.riteshsingh.Journal.App.services;

import net.riteshsingh.Journal.App.Entity.JournalEntry;
import net.riteshsingh.Journal.App.repository.JournalEntryRepostory;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Component
public class JournalEntryService {
    @Autowired
    private JournalEntryRepostory journalEntryRepostory;

    public void saveEntry(JournalEntry journalEntry){
        journalEntryRepostory.save(journalEntry);
    }

    public List<JournalEntry> getAll(){
        return  journalEntryRepostory.findAll();
    }

    public Optional<JournalEntry> findById(ObjectId id){
        return journalEntryRepostory.findById(id);
    }

    public void deleteById(ObjectId id){
        journalEntryRepostory.deleteById(id);
    }
}
