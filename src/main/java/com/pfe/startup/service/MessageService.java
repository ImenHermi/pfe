package com.pfe.startup.service;

import com.pfe.startup.dto.MessageDTO;
import com.pfe.startup.dto.MessageRequest;
import com.pfe.startup.entity.Message;
import com.pfe.startup.repository.MessageRepository;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MessageService {

    private final MessageRepository messageRepo;

    public MessageService(MessageRepository r) { messageRepo = r; }

    public List<MessageDTO> getConversation(String user, String other) {
        List<Message> msgs = messageRepo.findConversation(user, other);
        msgs.stream()
                .filter(m -> m.getReceiver().equals(user) && !m.isLu())
                .forEach(m -> { m.setLu(true); messageRepo.save(m); });
        return msgs.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public MessageDTO send(MessageRequest req, String sender) {
        if (req.getContent() == null || req.getContent().isBlank())
            throw new RuntimeException("Message vide");
        return toDTO(messageRepo.save(Message.builder()
                .sender(sender).receiver(req.getReceiver())
                .content(req.getContent().trim())
                .type(req.getType()).lu(false).build()));
    }

    public List<String> getContacts(String email) {
        return messageRepo.findContacts(email);
    }

    public long countUnread(String email) {
        return messageRepo.countByReceiverAndLuFalse(email);
    }

    private MessageDTO toDTO(Message m) {
        return MessageDTO.builder()
                .id(m.getId()).sender(m.getSender()).receiver(m.getReceiver())
                .content(m.getContent()).type(m.getType()).lu(m.isLu())
                .sentAt(m.getSentAt() != null
                        ? m.getSentAt().format(DateTimeFormatter.ofPattern("HH:mm")) : "")
                .build();
    }
}