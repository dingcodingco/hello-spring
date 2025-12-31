package ding.co.hellospring.exception;

// Exception(Checked) -> 컴파일러단에서 아주 깐깐하게 감시 -> 그래서 둘중하나를 해야합니다.
// 1) try catch
// 2) throws 를 붙여서 난 몰라, 나를 부른 놈이 알아서 처리해
// RuntimeException (Unchecked)
// 컴파일러가 신경 쓰지 않습니다. 코드를 짤 떄 아무런 에러표시가 없고, 프로그램이 실행되는 도중(Runtime)
// 에러가 발생하기 떄문에 런타임 Exception
// try catch 가 없더라도 크게 코드 구현시에 문제가 없습니다.
// Spring Transactional -> Checked Exception 롤백을 하지 않습니다.
// Unchecked Excepiton -> 발생하게 되면 자동 롤백
public class NameDuplicateException extends RuntimeException {
    public NameDuplicateException(String message) {
        super(message);
    }
}
