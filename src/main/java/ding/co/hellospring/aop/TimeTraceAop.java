package ding.co.hellospring.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect // 1. Aspect 요원.
@Component
public class TimeTraceAop {

    // 2. PointCut (작전 구역 / 타겟팅)
    @Around("execution(* ding.co.hellospring..*(..))")
    // 3. Advice (해야 될 임무)
    // 4. joinPoint AOP 를 적용할 수 있는 실행 지점 (메서드 호출, 생성자 호출)
    // 프로그램이 실행되다가 요원이 끼어들 수 있는 모든 틈새.
    public Object execute(ProceedingJoinPoint jointPoint) throws Throwable {
        long start = System.currentTimeMillis();
        System.out.println("지금 호출된 메소드는 무엇입니다 " + jointPoint.toString());
        try {
            return jointPoint.proceed();
        } finally {
            long finish = System.currentTimeMillis();
            long timeMs = finish -start;
            System.out.println("끝 났습니다 " + jointPoint + " " + timeMs);
        }
    }

}
