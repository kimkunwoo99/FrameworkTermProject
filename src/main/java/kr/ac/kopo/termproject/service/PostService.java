package kr.ac.kopo.termproject.service;

import kr.ac.kopo.termproject.entity.Post;
import kr.ac.kopo.termproject.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    public List<Post> findAll() {
        return postRepository.findAll();
    }

    public List<Post> findByAuthor(String author) {
        return postRepository.findByAuthor(author);
    }

    public Post findById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글 없음"));
    }

    public void save(Post post) {
        postRepository.save(post);
    }

    public void deleteById(Long id) {
        postRepository.deleteById(id);
    }

    public void delete(Long id) {
        postRepository.deleteById(id);
    }
    public void update(Long id, String title, String content) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("게시글 없음"));

        post.setTitle(title);
        post.setContent(content);

        postRepository.save(post);
    }
}
