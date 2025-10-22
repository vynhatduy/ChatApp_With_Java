package com.chatapp.repositories;

import com.chatapp.models.ChatMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    @Query("SELECT m FROM ChatMessage m "
            + "WHERE (m.sender = ?1 AND m.receiver = ?2) "
            + "   OR (m.sender = ?3 AND m.receiver = ?4) "
            + "ORDER BY m.createdAt ASC")
    Page<ChatMessage> findBySenderAndReceiver(String sender1, String receiver1,
            String sender2, String receiver2,
            Pageable pageable);
}
