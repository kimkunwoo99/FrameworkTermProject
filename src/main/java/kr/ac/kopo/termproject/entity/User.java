package kr.ac.kopo.termproject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;   // 아이디

    @Column(nullable = false)
    private String password;   // 비밀번호

    @Column(nullable = false)
    private String email;      // 이메일

    @Column(nullable = false)
    private String name;       // 이름

    @Column(length = 8)
    private String birth;      // 생년월일 (YYYYMMDD)

    @Column(length = 13)
    private String phone;      // 휴대폰번호 (010-xxxx-xxxx)

    private String role = "USER";
}