package com.example.Todo;
import com.example.Todo.TodoRepository;
import com.example.Todo.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/todos")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @PostMapping("/create")
    ResponseEntity<Todo> createuser(@RequestBody Todo todo) {
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<Todo> loginuser(@RequestBody Todo todo) {
        return ResponseEntity.ok(todoService.loginuser(todo));
    }

    @GetMapping("/{id}")
    ResponseEntity<Todo> getid(@PathVariable long id){
        return new ResponseEntity<> ( todoService.gettodobyid(id),HttpStatus.CREATED);
    }
    @GetMapping("Getting")
    ResponseEntity<List<Todo>> getall(){
        return todoService.getall();
    }

    @PutMapping("/puting")
    ResponseEntity<Todo> putting(@RequestParam Todo todo){
        return new ResponseEntity<>(todoService.PostbyId(todo), HttpStatus.CREATED);

    }
    @DeleteMapping("/{id}")
    ResponseEntity<String> delid(@PathVariable long id){
        todoService.del(id);
        return new ResponseEntity<>(todoService.success(),HttpStatus.CREATED) ;
    }
    @DeleteMapping("/deleting")
    public ResponseEntity<Map<String, String>> delAccount(@RequestBody Todo todo) {

        todoService.deleteAccount(todo);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Account deleted successfully");

        return ResponseEntity.ok(response);
    }





}
