package com.messageApp.service;

import com.messageApp.entity.Message;
import com.messageApp.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService{

    @Autowired
    private MessageRepository messageRepository;

    @Override
    public List<Message> getAllMessages() {
        return (List<Message>) messageRepository.findAll();
    }

    @Override
    public Message getMessageById(Long id_message) {
        return messageRepository.findById(id_message).get();
    }

    @Override
    public Message addMessage(Message message) {
        return messageRepository.save(message);
    }

    @Override
    public Message updateMessage(Message message) {
        return messageRepository.save(message);
    }

    @Override
    public String deleteMessage(Message message) {
        messageRepository.delete(message);
        return " message is deleted Successfully for id_message"+message.getId_message();
    }
}
