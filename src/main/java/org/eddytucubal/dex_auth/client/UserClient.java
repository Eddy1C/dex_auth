package org.eddytucubal.dex_auth.client;


import org.eddytucubal.dex_auth.dominio.dto.RegisterRequestDto;
import org.eddytucubal.dex_auth.dominio.dto.UserResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(name = "dex-db", url = "http://localhost:8083")
public interface UserClient {
    @GetMapping("/api/users/by-email/{email}")
    UserResponseDto obtenerPorEmail(@PathVariable("email") String email);

    @PostMapping("/api/users")
    UserResponseDto crearUsuario(@RequestBody RegisterRequestDto dto);
}