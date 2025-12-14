package kr.ac.kopo.termproject.controller;

import kr.ac.kopo.termproject.entity.User;
import kr.ac.kopo.termproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class SignupController {

    private final UserService userService;

    // 회원가입 페이지
    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    // 회원가입 처리
    @PostMapping("/signup")
    public String signup(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String passwordCheck,
            @RequestParam String email,
            @RequestParam String name,
            @RequestParam(required = false) String birth,
            @RequestParam(required = false) String phone,
            Model model
    ) {

        // ❌ 비밀번호 불일치
        if (!password.equals(passwordCheck)) {

            model.addAttribute("error", "비밀번호가 일치하지 않습니다.");

            // 🔥 입력값 유지 (비밀번호 제외)
            model.addAttribute("username", username);
            model.addAttribute("email", email);
            model.addAttribute("name", name);
            model.addAttribute("birth", birth);
            model.addAttribute("phone", phone);

            return "signup";
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password); // 암호화는 Service에서
        user.setEmail(email);
        user.setName(name);
        user.setBirth(birth);
        user.setPhone(phone);
        user.setRole("USER");

        userService.signup(user);

        return "redirect:/login";
    }
}
