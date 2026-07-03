package net.riteshsingh.Journal.App.repository;

import net.riteshsingh.Journal.App.Entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

                                                                // entity  idType
public interface JournalEntryRepostory extends MongoRepository<JournalEntry, ObjectId> {

}
