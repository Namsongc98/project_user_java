package com.example.project_manage.controller;

import com.example.project_manage.Dto.response.BaseResponseDto;
import com.example.project_manage.Dto.response.TokenResponse;
import com.example.project_manage.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    UserService userService;

//    @GetMapping
//    public ResponseEntity<BaseResponseDto<TokenResponse>> register(){
//        return "register";
//    }
}
