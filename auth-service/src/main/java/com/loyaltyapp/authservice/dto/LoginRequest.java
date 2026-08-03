package com.loyaltyapp.authservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequest {
    @NotBlank(message = "{errors.email.required}")
    @Email(message = "{errors.email.invalid}")
    private String email;

    @NotBlank(message = "{errors.password.required}")
    @Size(min = 8,max = 20, message = "{errors.password.size}")
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
}
