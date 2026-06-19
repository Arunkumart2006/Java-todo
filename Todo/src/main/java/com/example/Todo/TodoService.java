package com.example.Todo;

import com.example.Todo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository todoRepository;

    public Todo createTodo(Todo todo) {
        if (todoRepository.findByEmail(todo.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered");
        }
        return todoRepository.save(todo);
    }
    public  Todo gettodobyid(Long id){
        return todoRepository.getReferenceById(id);
    }
    public Todo PostbyId(Todo todo){
        return todoRepository.save(todo);
    }
    public void del(Long id){

        todoRepository.deleteAll();
    }

    public ResponseEntity<List<Todo>> getall() {
        List<Todo> todos = todoRepository.findAll();
        return ResponseEntity.ok(todos);
    }
    public String success(){
        return "Deleted";
    }


    public Todo loginuser(Todo todo) {
        Todo user = todoRepository.findByEmail(todo.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(todo.getPassword())) {
            throw new RuntimeException("Invalid password");
        }
        return user;
    }
    public void deleteAccount(Todo todo) {

        Todo user = todoRepository.findByEmail(todo.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(todo.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        todoRepository.delete(user);
    }
}
