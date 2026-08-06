package com.example.demo.Service;

import com.example.demo.Dto.UserRequestDto;
import com.example.demo.Dto.UserResponseDto;
import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // 1. 회원가입 로직
    @Transactional
    public String signUp(UserRequestDto.SignUp request) {
        // 아이디 중복 체크
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("이미 존재하는 아이디입니다.");
        }

        // 비밀번호 암호화 (예: 1234 -> $2a$10$e7x...)
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // 암호화된 비밀번호로 유저 객체 생성 후 DB 저장
        User user = new User(request.getUsername(), encodedPassword, request.getNickname());
        userRepository.save(user);

        return "회원가입이 완료되었습니다.";
    }

    // 2. 로그인 검증 로직
    @Transactional(readOnly = true)
    public UserResponseDto login(UserRequestDto.Login request) {
        // 아이디로 DB 조회 (없으면 예외 발생)
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 아이디입니다."));

        // 입력받은 비밀번호와 DB에 들어있는 암호화된 비밀번호 비교
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        // 로그인 성공 시 비밀번호를 제외한 유저 정보를 DTO에 담아 반환
        return new UserResponseDto(user.getId(), user.getUsername(), user.getNickname());
    }
}