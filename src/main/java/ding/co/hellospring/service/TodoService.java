package ding.co.hellospring.service;

import ding.co.hellospring.dto.TodoCreateRequest;
import ding.co.hellospring.exception.UserNotFoundException;
import ding.co.hellospring.model.Todo;
import ding.co.hellospring.model.User;
import ding.co.hellospring.repository.TodoRepository;
import ding.co.hellospring.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class TodoService {
    private final UserRepository userRepository;
    private final TodoRepository todoRepository;

    public Todo createTodo(Long userId, TodoCreateRequest request) {
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("투두를 생성하려는데 유저가 없네요"));
        Todo newTodo = request.toEntity(user);
        return todoRepository.save(newTodo);
    }

    public Todo completeTodo(Long userId, Long todoId) {

        // 할일을 찾았음 (TOdo 가 존재하는지 파악을 해야함.)
        Todo todo = todoRepository.findById(todoId).orElseThrow(() -> new RuntimeException("할일을 찾을 수 없다"));
        // 이 할일이 userId 의 것이 맞는지 검증해야합니다.
        // 이 로직들은 절차 지향적이다.
//        if (!todo.getUser().getId().equals(userId)) {
//            throw new RuntimeException("권한이 없는 것 같은데용?" + todo.getUser().getId() + " != " + userId);
//        }
//        todo.setCompleted(true);
        // 엔티티에게 행동을 지시해서 스스로 판단할 수 있도록 만듦.
        todo.validateOwnership(userId);
        todo.complete();

        return todo;
    }

    public void deleteTodo(Long userId, Long todoId) {
        // 할일을 찾았음 (TOdo 가 존재하는지 파악을 해야함.)
        Todo todo = todoRepository.findById(todoId).orElseThrow(() -> new RuntimeException("할일을 찾을 수 없다"));
        // 이 할일이 userId 의 것이 맞는지 검증해야합니다.
        todo.validateOwnership(userId);

        todoRepository.delete(todo);
    }

    public List<Todo> getTodosByUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException("ID " + userId + " 에 대한 사용자를 찾을 수가 없다.")
        );
        return todoRepository.findByUser(user);
    }
}
