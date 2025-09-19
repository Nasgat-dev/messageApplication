package com.messageApp.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Table(name = "message")

public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "id_message")
    private Long id_message;
    @Column(name = "id_sender")
    private Long id_sender;
    @Column(name = "id_recipient")
    private Long id_recipient;
    @Column(name = "body_message")
    private String body_message;
    @Column(name = "status")
    private String status;

    @CreationTimestamp
    @Column(name = "created_at")
    private Date created_at;
}
