package com.messageApp.repository;

import com.messageApp.entity.Message;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
@Repository

public interface MessageRepository extends CrudRepository<Message, Long> {
}
