package com.example.forum.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="thread")
@Getter
@Setter
@NoArgsConstructor 
@AllArgsConstructor

public class ForumThread {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long tid;
    private Long tuid;

    private String ttitle;

    public ForumThread(String title, Long userId) {
        this.ttitle = title;
        this.tuid = userId;
    }
}
