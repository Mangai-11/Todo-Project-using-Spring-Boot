package com.example.Todo.repository;

import com.example.Todo.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepo extends JpaRepository <Todo,Integer> {



    List<Todo> findByid(int id);
}
