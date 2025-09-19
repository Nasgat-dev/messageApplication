package com.messageApp.controller;


import com.messageApp.entity.Message;
import com.messageApp.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(maxAge = 3600)
@RestController
public class MessageController {
    @Autowired
    private MessageService messageService;

    @GetMapping("/message")
    public ResponseEntity<List<Message>> getAllMessages() {
        return ResponseEntity.ok(messageService.getAllMessages());
    }

    @GetMapping("/message/{id_message}")
    public ResponseEntity<Message> getMessageById(@PathVariable(value="id_message") Long id_message){
        return ResponseEntity.ok(messageService.getMessageById(id_message));
    }

    @PostMapping("/message")
    public ResponseEntity<Message> createMessage(@RequestBody Message message){
        return ResponseEntity.ok(messageService.addMessage(message));
    }

    @PatchMapping("/message/{id_message}")
    public ResponseEntity<Message> updateMessage(@RequestBody Message message,@PathVariable(value="id_message") Long id_message){
        Message empObj = messageService.getMessageById(id_message);
        if (empObj!=null){
            empObj.setId_sender(message.getId_sender());
            empObj.setId_recipient(message.getId_recipient());
            empObj.setBody_message(message.getBody_message());
            empObj.setStatus(message.getStatus());
        }
        return ResponseEntity.ok(messageService.updateMessage(empObj));
    }

    @DeleteMapping("/message/{id_message}")
    public ResponseEntity<String> updateMessage(@PathVariable(value="id_message") Long id_message){
        Message empObj=messageService.getMessageById(id_message);
        String deleteMsg=null;
        if (empObj!=null){
            deleteMsg=messageService.deleteMessage(empObj);
        }
        return ResponseEntity.ok(deleteMsg);
    }










}
