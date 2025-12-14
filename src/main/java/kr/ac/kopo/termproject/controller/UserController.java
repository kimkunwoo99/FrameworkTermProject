package kr.ac.kopo.termproject.controller;

import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.termproject.entity.User;
import kr.ac.kopo.termproject.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    // 로그인 페이지
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // 로그인 처리
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        User user = userService.login(username, password);

        if (user == null) {
            model.addAttribute("error", "아이디 또는 비밀번호가 올바르지 않습니다.");
            model.addAttribute("username", username);
            return "login";
        }

        session.setAttribute("user", user);

        // 관리자
        if ("ADMIN".equals(user.getRole())) {
            return "redirect:/admin";
        }

        // 일반 사용자 → index.html
        return "redirect:/";
    }

    // 로그아웃
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
