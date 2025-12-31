package ding.co.hellospring.controller;


import ding.co.hellospring.dto.TodoCreateRequest;
import ding.co.hellospring.model.Todo;
import ding.co.hellospring.service.TodoService;
import ding.co.hellospring.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoService todoService;

 // POST "/api/todos" -> createTodo

    @PostMapping
    public ResponseEntity<Todo> createTodo(
            @RequestParam Long userId,
            @Valid @RequestBody TodoCreateRequest request
            ) {
        Todo todo = todoService.createTodo(
                userId,
                request
        );
        return new ResponseEntity<>(todo, HttpStatus.CREATED);
    }
    // GET "/api/todos" -> getTodo
    @GetMapping
    public ResponseEntity<List<Todo>> getTodosByUser(
            @RequestParam Long userId
    ) {
        List<Todo> todos = todoService.getTodosByUser(userId);
        return new ResponseEntity<>(todos, HttpStatus.OK);
    }
    // C  R   U  D
    // GET POST PUT DELETE
    // PUT 이 아니라 PATCH?  PATCH : 리소스의 일부만 수정 / PUT 전체를 덮어쓴다.
    @PatchMapping("/{todoId}/complete")
    public ResponseEntity<Todo> completeTodo(
            @RequestParam Long userId,
            @PathVariable Long todoId
    ) {
        Todo updatedTodo = todoService.completeTodo(userId, todoId);
        return ResponseEntity.ok(updatedTodo);
    }

    @DeleteMapping("/{todoId}")
    public ResponseEntity<Void> deleteTodo(
            @RequestParam Long userId, // 토큰 발급 받고, 이 토큰을 http header 라는 곳에 담아 알아서 누가 요청했는지
            // 서버 측에서 파악할 수 있또록 만들어야 합니다. 이 보안 관련된 내용은 또
            @PathVariable Long todoId
    ) {
        todoService.deleteTodo(userId, todoId);
        return ResponseEntity.ok().build();
    }
}
