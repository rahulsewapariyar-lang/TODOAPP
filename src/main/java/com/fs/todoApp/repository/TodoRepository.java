package com.fs.todoApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fs.todoApp.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
    
}
