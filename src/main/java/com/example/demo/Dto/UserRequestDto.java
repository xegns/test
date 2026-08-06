package com.example.demo.Dto;

import lombok.Getter;
import lombok.Setter;

public class UserRequestDto {

    // 1. 회원가입할 때 넘어오는 데이터 상자
    @Getter
    @Setter
    public static class SignUp {
        private String username;
        private String password;
        private String nickname;
    }

    // 2. 로그인할 때 넘어오는 데이터 상자
    @Getter
    @Setter
    public static class Login {
        private String username;
        private String password;
    }
}