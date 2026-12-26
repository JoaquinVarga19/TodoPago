package com.todopago.backend.dto;

public record LoginRequest(
    String email,
    String password
) {}