package org.eddytucubal.dex_auth.client;


import org.eddytucubal.dex_auth.dominio.dto.RegisterRequestDto;
import org.eddytucubal.dex_auth.dominio.dto.UserDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(name = "dex-db")public interface UserClient {
    @GetMapping("/users/by-username/{username}")
    UserDto getByUsername(@PathVariable String username);

    @PostMapping("/users/register")
    UserDto register(@RequestBody RegisterRequestDto dto);
}