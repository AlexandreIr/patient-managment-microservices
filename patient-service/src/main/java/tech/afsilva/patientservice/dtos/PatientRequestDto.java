package tech.afsilva.patientservice.dtos;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record PatientRequestDto(
            @NotBlank(message = "First name cannot be blank")
            @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
            String firstName,
            @NotBlank(message = "Last name cannot be blank")
            @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
            String lastName,
            @Email(message = "Invalid email")
            @Column(unique = true)
            @NotBlank(message = "Email is required")
            String email,
            @NotBlank(message = "Phone number cannot be blank")
            String phoneNumber,
            @NotBlank(message = "Date of birth cannot be blank")
            String dateOfBirth,
            @NotNull(message = "Gender cannot be blank")
            Character gender,
            String address
            ) {
}
