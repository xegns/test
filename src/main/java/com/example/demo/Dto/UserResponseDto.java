package com.example.demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserResponseDto {
    private Long id;
    private String username;
    private String nickname;
    // (비밀번호 password는 보안상 일부로 넣지 않았습니다!)
}
