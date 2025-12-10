package com.example.Todo.Controller;

import com.example.Todo.model.Todo;
import com.example.Todo.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TodoController {

    @Autowired
    TodoService todoService;

    @GetMapping("/alltodo")
    public List<Todo> gettodo(Todo todo){
        return todoService.gettodo();
    }

    @GetMapping("/todo/{id}")
    public List<Todo> gettodoById(@PathVariable("id")int id){
        return todoService. gettodoById(id);
    }

    @PostMapping("/addtodo")
    public Todo addlist(@RequestBody Todo todo){
        return    todoService.addlist(todo);

    }

    @DeleteMapping("/delete")
    public String deletetodo(){
        todoService.deletetodo();
        return "deleted";
    }


    @DeleteMapping("/delete/{id}")
    public String deletetodobyid(@PathVariable("id")int id){
        todoService.deletetodobyid(id);
        return "deleted by id";
    }
   @PutMapping("/update/{id}")
    public Todo updatetodo(@PathVariable int id,@RequestBody Todo newTodo){
        return todoService.updatetodo(id,newTodo);
   }
    }




