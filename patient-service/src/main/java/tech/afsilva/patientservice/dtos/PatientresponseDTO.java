package tech.afsilva.patientservice.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientresponseDTO {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private Character gender;
    private String address;
}
