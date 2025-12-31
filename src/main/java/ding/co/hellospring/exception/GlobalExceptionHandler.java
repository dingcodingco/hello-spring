package ding.co.hellospring.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

// RestControllerAdvice 에 대해서 어노테이션을 붙여놓은 것들을  findAnnotatedBeans 에서 찾아줌.
// 그리고 그 찾은 것들을 가지고 ExceptionHandlerExceptionResolver 에서 등록을 해둠.
// 그리고 나서 실제 에러가 발생하면, DispatcherServlet 에서 ExceptionHandlerExceptionResolver 야 너 혹시 이미 등록된
// 에러 처리 로직 없니? 라고 물어봅니다.
// 그러면, 어 이 에러 타입에 대해서는 이미 등록되어있는 메소드가 있네요? 바로 handleUserNotFoundException 메소드입니다.
// 라고 한 다음에 아 그러면 이 로직 실행시킬게, 하고 나서 반환값이 ResponseEntity 네? 그럼 ResponseEntity 이거에 맞춰서
// 응답값을 포맷해서 내려줄게.

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFoundException(UserNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse("USER_NOT_FOUND", ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NameDuplicateException.class)
    public ResponseEntity<ErrorResponse> handleEmailDuplicateException(NameDuplicateException ex) {
        ErrorResponse errorResponse = new ErrorResponse("EMAIL_DUPLICATE", ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        BindingResult bindingResult = ex.getBindingResult();
        String errorMessage = bindingResult.getFieldErrors().stream().map(
                fieldError -> fieldError.getField() + " :" + fieldError.getDefaultMessage()
        ).collect(Collectors.joining(", "));
        ErrorResponse errorResponse = new ErrorResponse("INVALID_INPUT_VALUE", errorMessage);

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex) {
        ErrorResponse errorResponse = new ErrorResponse("INTERNAL_SERVER_ERROR", ex.getMessage());

        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }


}
