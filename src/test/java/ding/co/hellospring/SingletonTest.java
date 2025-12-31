package ding.co.hellospring;


import ding.co.hellospring.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
public class SingletonTest {
    @Autowired
    ApplicationContext ac;


    @Test
    void pureJava() {
        UserService userService1 = new UserService(null, null);
        UserService userService2 = new UserService(null, null);

        System.out.println("pure1 = " +userService1);
        System.out.println("pure2 = " +userService2);
    }

    @Test
    void springSingleton() {
        Object bean1 = ac.getBean(UserService.class);
        Object bean2 = ac.getBean(UserService.class);

        System.out.println("bean1 = " +bean1);
        System.out.println("bean2 = " +bean2);
    }
}
