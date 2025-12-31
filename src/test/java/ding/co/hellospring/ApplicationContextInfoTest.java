package ding.co.hellospring;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest
public class ApplicationContextInfoTest {

    @Autowired
    ApplicationContext ac;

    @Test
    void findAllBean() {


        System.out.println("sdisdisdisdisdi");
        System.out.println("sdisdisdisdisdi" + 8*2) ;

        String[] allBeanNames = ac.getBeanDefinitionNames();
        // 장부 안에
        // 영식이, 삼식이, 딩코이, 코딩이
        // 영식이 데려와주세요~ 그러면 영식이 데려왔습니다!


        for (String beanName: allBeanNames) {
            Object bean = ac.getBean(beanName);

            System.out.println("이름: " + beanName +"객체 정보" + bean);
        }
    }
}
