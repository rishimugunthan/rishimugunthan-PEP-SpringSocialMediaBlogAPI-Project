package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.repository.MessageRepository;
import com.example.entity.Message;

@Service
public class MessageService {

  @Autowired
  private MessageRepository messageRepository;
  public Message createMessage(Message message) {
    if(message.getMessageText() == null || message.getMessageText().isBlank() ||
        message.getMessageText().length() > 255) {
          return null;
        }
        return messageRepository.save(message);
  }
  public List<Message> getAllMessage() {
    return messageRepository.findAll();
  }

  public Message getMessageById(Integer messageId) {
    return messageRepository.findById(messageId).orElse(null);
  }
  public Integer deleteMessage(Integer messageId) {
    if( !messageRepository.existsById(messageId)) {
      return 0;
    }
    messageRepository.deleteById(messageId);
    return 1;
  }

  public Integer updatMessage(Integer messageId, Message updatedMessage) {

    Message existing = messageRepository.findById(messageId).orElse(null);

    if (existing == null) {
        return null;
    }

    if (updatedMessage.getMessageText() == null ||
        updatedMessage.getMessageText().isBlank() ||
        updatedMessage.getMessageText().length() > 255) {
        return null;
    }

    existing.setMessageText(updatedMessage.getMessageText());

    messageRepository.save(existing);

    return 1;
}

  public List<Message> getMessageByAccount(Integer accountId) {
    return messageRepository.findByPostedBy(accountId);
  }
}
