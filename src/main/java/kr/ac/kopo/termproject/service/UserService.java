package kr.ac.kopo.termproject.service;

import kr.ac.kopo.termproject.entity.User;

public interface UserService {

    // 로그인 (아이디 + 평문 비밀번호)
    User login(String username, String password);

    // 회원가입
    void signup(User user);
}