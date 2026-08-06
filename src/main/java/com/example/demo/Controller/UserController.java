package com.example.demo.Controller;

import com.example.demo.Dto.UserRequestDto;
import com.example.demo.Dto.UserResponseDto;
import com.example.demo.Service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // 1. 회원가입 API
    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody UserRequestDto.SignUp request) {
        String result = userService.signUp(request);
        return ResponseEntity.ok(result);
    }

    // 2. 로그인 API (세션에 유저 정보 저장)
    @PostMapping("/login")
    public ResponseEntity<UserResponseDto> login(@RequestBody UserRequestDto.Login request, HttpServletRequest servletRequest) {
        UserResponseDto loginUser = userService.login(request);

        // 세션이 없으면 새로 생성 (true)
        HttpSession session = servletRequest.getSession(true);
        // 세션 상자에 "LOGIN_USER"라는 이름으로 로그인된 유저 객체 담기
        session.setAttribute("LOGIN_USER", loginUser);

        return ResponseEntity.ok(loginUser);
    }

    // 3. 로그아웃 API (세션 지우기)
    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest servletRequest) {
        // 기존 세션이 있으면 가져오고, 없으면 null (false)
        HttpSession session = servletRequest.getSession(false);
        if (session != null) {
            session.invalidate(); // 세션 파기 (로그아웃 처리)
        }
        return ResponseEntity.ok("로그아웃 되었습니다.");
    }
}