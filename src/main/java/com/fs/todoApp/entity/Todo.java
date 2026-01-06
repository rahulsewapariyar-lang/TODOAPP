package com.fs.todoApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Todo {
    @Id
    @GeneratedValue
    private Long id;

    private String title;
    private boolean completed;

    // Constructors
    public Todo() {}
    public Todo(String title) {
        this.title = title;
        this.completed = false;
    }
}
