package com.jonazkie.funcar.DTO;

public record AuthResponse(String token, String username, Long expiresAt) {
}
