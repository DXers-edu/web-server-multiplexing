package com.dxers.web_server_multiplexing.service;

import com.dxers.web_server_multiplexing.dto.request.auth.SignInRequestDto;
import com.dxers.web_server_multiplexing.dto.request.auth.SignUpRequestDto;

import jakarta.servlet.http.HttpSession;

public interface AuthService {
    String signIn (SignInRequestDto dto, HttpSession session);
    String signUp (SignUpRequestDto dto);
}
