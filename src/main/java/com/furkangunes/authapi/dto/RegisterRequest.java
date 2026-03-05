package com.furkangunes.authapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

    @NotBlank(message = "Username boş olamaz")
    @Size(min = 3, max = 20)
    String username,

    @Email(message = "Geçerli bir email girin")
    @NotBlank
    String email,

    @NotBlank
    @Size(min = 6, message = "Password en az 6 karakter olmalı")
    String password

) {}
