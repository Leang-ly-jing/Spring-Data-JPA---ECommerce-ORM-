package co.istad.ite_database.features.auth.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterRequest(
        @NotBlank(message = "username can't be null")
        String username,
        @NotBlank(message = "password can't be null")
        String password,
        @NotBlank(message = "confirm can't be null")
        String confirmedPassword,
        @NotBlank(message = "email can't be null")
        String email,
        @NotBlank(message = "firstName can't be null")
        String firstName,
        @NotBlank(message = "lastName can't be null")
        String lastName,
        @NotBlank(message = "phoneNumber can't be null")
        String phoneNumber
) {
}
