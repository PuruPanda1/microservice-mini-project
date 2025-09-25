package com.encora.purab.base_domain.entity.mail;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "mails")
public class Mail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long mailId;
    String mailFrom;
    String mailTo;
    String subject;
    String content;
}
