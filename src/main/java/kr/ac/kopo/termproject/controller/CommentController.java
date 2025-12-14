package kr.ac.kopo.termproject.controller;

import kr.ac.kopo.termproject.entity.Comment;
import kr.ac.kopo.termproject.entity.User;
import kr.ac.kopo.termproject.service.CommentService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/comment")
public class CommentController {

    private final CommentService commentService;

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Long postId = commentService.delete(id, user.getUsername());
        return "redirect:/post/" + postId;
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id,
                           HttpSession session,
                           Model model) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Comment comment = commentService.findById(id);
        if (!comment.getAuthor().equals(user.getUsername())) {
            return "redirect:/post/" + comment.getPost().getId();
        }

        model.addAttribute("user", user);
        model.addAttribute("comment", comment);
        return "comment_edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id,
                       @RequestParam String content,
                       HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        commentService.update(id, content, user.getUsername());

        Long postId = commentService.findById(id)
                .getPost()
                .getId();

        return "redirect:/post/" + postId;
    }
}
