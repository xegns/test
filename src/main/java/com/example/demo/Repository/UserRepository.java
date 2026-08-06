package com.example.demo.Repository;

import com.example.demo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // 1. 로그인할 때 아이디(username)로 유저 정보를 찾아오는 기능
    Optional<User> findByUsername(String username);

    // 2. 회원가입할 때 이미 똑같은 아이디가 있는지 중복 검사하는 기능
    boolean existsByUsername(String username);
}