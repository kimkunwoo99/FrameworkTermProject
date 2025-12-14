package kr.ac.kopo.termproject.controller;

import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.termproject.entity.Post;
import kr.ac.kopo.termproject.entity.User;
import kr.ac.kopo.termproject.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final PostService postService;

    public AdminController(PostService postService) {
        this.postService = postService;
    }

    // ✅ 관리자 홈
    @GetMapping("")
    public String adminPage(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "redirect:/login";
        if (!"ADMIN".equals(user.getRole())) return "redirect:/";

        model.addAttribute("admin", user);
        return "admin/index";
    }

    // ✅ 관리자 글 목록
    @GetMapping("/posts")
    public String adminPostList(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "redirect:/login";
        if (!"ADMIN".equals(user.getRole())) return "redirect:/";

        List<Post> posts = postService.findAll();
        model.addAttribute("posts", posts);

        return "admin/post_list";
    }

    // ✅ 관리자 글 수정 폼
    @GetMapping("/posts/edit/{id}")
    public String editPostForm(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "redirect:/login";
        if (!"ADMIN".equals(user.getRole())) return "redirect:/";

        Post post = postService.findById(id);
        if (post == null) return "redirect:/admin/posts";

        model.addAttribute("post", post);
        return "admin/post_edit";
    }

    // ✅ 관리자 글 수정 처리
    @PostMapping("/posts/edit/{id}")
    public String editPost(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam String content,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "redirect:/login";
        if (!"ADMIN".equals(user.getRole())) return "redirect:/";

        postService.update(id, title, content);
        return "redirect:/admin/posts";
    }

    // ✅ 관리자 글 삭제
    @GetMapping("/posts/delete/{id}")
    public String deletePost(
            @PathVariable Long id,
            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) return "redirect:/login";
        if (!"ADMIN".equals(user.getRole())) return "redirect:/";

        postService.deleteById(id);
        return "redirect:/admin/posts";
    }
}
