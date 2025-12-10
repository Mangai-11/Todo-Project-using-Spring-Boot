package com.example.Todo.service;

import com.example.Todo.model.Todo;
import com.example.Todo.repository.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {


    @Autowired
    TodoRepo todoRepo;


    public List<Todo> gettodo() {
         return todoRepo.findAll();
    }

    public List<Todo> gettodoById(int id) {
        return todoRepo.findByid(id);
    }

    public Todo addlist(Todo todo) {
      return todoRepo.save(todo);
    }


    public void deletetodo() {
         todoRepo.deleteAll();
    }

    public void deletetodobyid(int id) {
        todoRepo.deleteById(id);
    }


    public Todo updatetodo(int id, Todo newTodo) {
        Todo existingTodo = todoRepo.findById(id).orElse(null);
        if (existingTodo != null) {
            existingTodo.setDescription(newTodo.getDescription());
            existingTodo.setTitle(newTodo.getTitle());
            existingTodo.setCompleted(newTodo.getCompleted());

        }
    else{
        existingTodo=newTodo;
        existingTodo.setId(newTodo.getId());
        existingTodo.setDescription(newTodo.getDescription());
        existingTodo.setTitle(newTodo.getTitle());
        existingTodo.setCompleted(newTodo.getCompleted());
        }
    return todoRepo.save(existingTodo);
    }
}

