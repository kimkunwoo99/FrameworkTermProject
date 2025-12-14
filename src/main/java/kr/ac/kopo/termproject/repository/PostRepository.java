package kr.ac.kopo.termproject.repository;

import kr.ac.kopo.termproject.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    // 👇 특정 작성자(author)의 글만 조회하는 기능
    List<Post> findByAuthor(String author);
}
