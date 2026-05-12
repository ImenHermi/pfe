package com.pfe.startup.controller;

import com.pfe.startup.dto.*;
import com.pfe.startup.service.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService messageService;
    public MessageController(MessageService m) { messageService = m; }

    @GetMapping("/conversation")
    public ResponseEntity<List<MessageDTO>> getConversation(
            @RequestParam String with, Authentication auth) {
        return ResponseEntity.ok(messageService.getConversation(auth.getName(), with));
    }

    @GetMapping("/contacts")
    public ResponseEntity<List<String>> getContacts(Authentication auth) {
        return ResponseEntity.ok(messageService.getContacts(auth.getName()));
    }

    @GetMapping("/unread")
    public ResponseEntity<Map<String, Long>> countUnread(Authentication auth) {
        return ResponseEntity.ok(Map.of("count", messageService.countUnread(auth.getName())));
    }

    @PostMapping("/send")
    public ResponseEntity<MessageDTO> send(@RequestBody MessageRequest req, Authentication auth) {
        return ResponseEntity.ok(messageService.send(req, auth.getName()));
    }
}