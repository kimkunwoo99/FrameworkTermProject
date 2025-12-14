package kr.ac.kopo.termproject.controller;

import kr.ac.kopo.termproject.entity.Post;
import kr.ac.kopo.termproject.entity.User;
import kr.ac.kopo.termproject.service.CommentService;
import kr.ac.kopo.termproject.service.PostService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;
    private final CommentService commentService;

    /* =========================
       게시글 목록
    ========================= */
    @GetMapping("/posts")
    public String postList(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        model.addAttribute("user", user);
        model.addAttribute("posts", postService.findAll());
        return "post_list";
    }

    /* =========================
       게시글 상세 + 댓글 (GET 단일)
    ========================= */
    @GetMapping("/post/{id}")
    public String viewPost(@PathVariable Long id,
                           HttpSession session,
                           Model model) {

        User user = (User) session.getAttribute("user");
        Post post = postService.findById(id);

        model.addAttribute("user", user); // null 가능
        model.addAttribute("post", post);
        model.addAttribute("comments", commentService.findByPost(id));

        return "post_detail";
    }

    /* =========================
       글쓰기 페이지
    ========================= */
    @GetMapping("/post/write")
    public String writePage(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        model.addAttribute("user", user);
        return "post_write";
    }

    /* =========================
       글쓰기 처리
    ========================= */
    @PostMapping("/post/write")
    public String write(@RequestParam String title,
                        @RequestParam String content,
                        HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Post post = new Post(title, content, user.getUsername());
        postService.save(post);

        return "redirect:/posts";
    }

    /* =========================
       게시글 수정 페이지
    ========================= */
    @GetMapping("/post/edit/{id}")
    public String editPage(@PathVariable Long id,
                           HttpSession session,
                           Model model) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Post post = postService.findById(id);
        if (!post.getAuthor().equals(user.getUsername())) {
            return "redirect:/posts";
        }

        model.addAttribute("user", user);
        model.addAttribute("post", post);
        return "post_edit";
    }

    /* =========================
       게시글 수정 처리
    ========================= */
    @PostMapping("/post/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String title,
                       @RequestParam String content,
                       HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Post post = postService.findById(id);
        if (!post.getAuthor().equals(user.getUsername())) {
            return "redirect:/posts";
        }

        post.setTitle(title);
        post.setContent(content);
        postService.save(post);

        return "redirect:/post/" + id;
    }

    /* =========================
       게시글 삭제
    ========================= */
    @PostMapping("/post/delete/{id}")
    public String delete(@PathVariable Long id,
                         HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Post post = postService.findById(id);
        if (!post.getAuthor().equals(user.getUsername())) {
            return "redirect:/posts";
        }

        postService.delete(id);
        return "redirect:/posts";
    }

    /* =========================
       댓글 작성
    ========================= */
    @PostMapping("/post/{id}/comment")
    public String writeComment(@PathVariable Long id,
                               @RequestParam String content,
                               HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        commentService.save(id, content, user.getUsername());
        return "redirect:/post/" + id;
    }
    @GetMapping("/my-posts")
    public String myPosts(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        model.addAttribute("user", user);
        model.addAttribute("posts",
                postService.findByAuthor(user.getUsername()));

        return "post_list"; // 기존 목록 재사용
    }

}
