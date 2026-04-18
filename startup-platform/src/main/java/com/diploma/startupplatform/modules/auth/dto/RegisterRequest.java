package com.diploma.startupplatform.modules.auth.dto;

import com.diploma.startupplatform.modules.user.entity.Role;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.Set;

@Data
public class RegisterRequest {

    @NotBlank(message = "Email kiritilishi shart")
    @Email(message = "Email formati noto'g'ri")
    private String email;

    @NotBlank(message = "Username kiritilishi shart")
    @Size(min = 3, max = 50, message = "Username 3-50 belgi orasida bo'lishi kerak")
    @Pattern(regexp = "^[a-zA-Z0-9_-]+$", message = "Username faqat harf, raqam, _ va - bo'lishi mumkin")
    private String username;

    @NotBlank(message = "Parol kiritilishi shart")
    @Size(min = 8, message = "Parol kamida 8 belgi bo'lishi kerak")
    private String password;

    @Size(max = 100)
    private String firstName;

    @Size(max = 100)
    private String lastName;

    @NotEmpty(message = "Kamida bitta rol tanlanishi kerak")
    private Set<Role> roles;
}
