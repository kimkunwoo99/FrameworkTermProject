package kr.ac.kopo.termproject.service;

import kr.ac.kopo.termproject.entity.Comment;
import kr.ac.kopo.termproject.entity.Post;
import kr.ac.kopo.termproject.repository.CommentRepository;
import kr.ac.kopo.termproject.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    public void save(Long postId, String content, String author) {

        // 🔥 반드시 실제 Post 엔티티를 조회
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("게시글이 존재하지 않습니다."));

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setAuthor(author);
        comment.setPost(post);   // ✅ 여기 핵심

        commentRepository.save(comment);
    }

    public Long delete(Long commentId, String username) {
        Comment comment = findById(commentId);

        if (!comment.getAuthor().equals(username)) {
            throw new IllegalStateException("삭제 권한 없음");
        }

        Long postId = comment.getPost().getId();
        commentRepository.delete(comment);
        return postId;
    }

    public Comment findById(Long id) {
        return commentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("댓글이 존재하지 않습니다."));
    }
    public void update(Long commentId, String content, String username) {
        Comment comment = findById(commentId);

        if (!comment.getAuthor().equals(username)) {
            throw new IllegalStateException("수정 권한 없음");
        }

        comment.setContent(content);
        commentRepository.save(comment);
    }
    public List<Comment> findByPost(Long postId) {
        return commentRepository.findByPostIdOrderByCreatedAtAsc(postId);
    }

}