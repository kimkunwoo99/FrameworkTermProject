package kr.ac.kopo.termproject.service;

import kr.ac.kopo.termproject.entity.User;
import kr.ac.kopo.termproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    // ✅ 로그인
    @Override
    public User login(String username, String password) {

        User user = userRepository.findByUsername(username);

        if (user == null) {
            return null;
        }

        // 🔐 BCrypt 비밀번호 비교
        if (!encoder.matches(password, user.getPassword())) {
            return null;
        }

        return user;
    }

    // ✅ 회원가입
    @Override
    public void signup(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
    }
}
