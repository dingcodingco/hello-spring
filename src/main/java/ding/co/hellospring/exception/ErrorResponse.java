package ding.co.hellospring.exception;


public class ErrorResponse {
    private String errorCode;
    private String message;

    // 생성자
    public ErrorResponse(String errorCode, String message) {
        this.errorCode = errorCode;
        this.message = message;
    }

    // Getter (JSON 변환을 위해 필수!)
    public String getErrorCode() { return errorCode; }
    public String getMessage() { return message; }
}