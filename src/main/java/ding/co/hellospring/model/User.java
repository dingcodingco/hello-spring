package ding.co.hellospring.model;

import jakarta.persistence.*;

import java.util.List;

@Table(name = "users")
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 사용자의 고유 id (식별자)
    private String name;
    private String email;
    private int age;
    private int age22;
    private boolean isTeacher;
    private String encodedPassword;

//    {
//        "name": "이름 대충333",
//            "age": 24
//    }d

    public User() {

    }
    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
