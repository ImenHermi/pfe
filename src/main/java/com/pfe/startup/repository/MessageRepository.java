package com.pfe.startup.repository;
import com.pfe.startup.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface MessageRepository extends JpaRepository<Message, Long> {
    @Query("SELECT m FROM Message m WHERE (m.sender=:u AND m.receiver=:o) OR (m.sender=:o AND m.receiver=:u) ORDER BY m.sentAt ASC")
    List<Message> findConversation(@Param("u") String u, @Param("o") String o);
    long countByReceiverAndLuFalse(String receiver);
    @Query("SELECT DISTINCT CASE WHEN m.sender=:u THEN m.receiver ELSE m.sender END FROM Message m WHERE m.sender=:u OR m.receiver=:u")
    List<String> findContacts(@Param("u") String u);
}