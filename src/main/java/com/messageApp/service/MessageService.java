package com.messageApp.service;

import java.util.List;
import com.messageApp.entity.Message;

public interface MessageService {
    List<Message> getAllMessages();
    Message getMessageById(Long id_message);
    Message addMessage(Message message);
    Message updateMessage(Message message);
    String deleteMessage(Message message);
}
