package com.todopago.backend.dto;

public record AuthResponse(
    String token,
    String email
) {}