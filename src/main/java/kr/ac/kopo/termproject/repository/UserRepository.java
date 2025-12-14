package kr.ac.kopo.termproject.repository;

import kr.ac.kopo.termproject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
}
