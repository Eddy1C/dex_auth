package org.eddytucubal.dex_auth.api.controller;

import lombok.RequiredArgsConstructor;
import org.eddytucubal.dex_auth.dominio.dto.LoginRequestDto;
import org.eddytucubal.dex_auth.dominio.dto.LoginResponseDto;
import org.eddytucubal.dex_auth.dominio.dto.RegisterRequestDto;
import org.eddytucubal.dex_auth.dominio.dto.RegisterResponseDto;
import org.eddytucubal.dex_auth.dominio.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuhtController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponseDto> register(@RequestBody RegisterRequestDto dto) {
        return ResponseEntity.ok(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto dto) {
        return ResponseEntity.ok(authService.login(dto));
    }
}