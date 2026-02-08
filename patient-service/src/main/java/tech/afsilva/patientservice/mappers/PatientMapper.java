package tech.afsilva.patientservice.mappers;

import org.springframework.stereotype.Service;
import tech.afsilva.patientservice.dtos.PatientRequestDto;
import tech.afsilva.patientservice.dtos.PatientresponseDTO;
import tech.afsilva.patientservice.model.Patient;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class PatientMapper {
    private static final DateTimeFormatter DOB_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");


    public Patient toPatient(PatientRequestDto patientDto){
        Patient patient = new Patient();
        patient.setFirstName(patientDto.firstName());
        patient.setLastName(patientDto.lastName());
        patient.setEmail(patientDto.email());
        patient.setPhoneNumber(patientDto.phoneNumber());
        patient.setDateOfBirth(LocalDate.parse(patientDto.dateOfBirth(), DOB_FORMATTER));
        patient.setGender(patientDto.gender());
        patient.setAddress(patientDto.address());
        return patient;
    }

    public PatientresponseDTO toResponseDTO(Patient patient){
        PatientresponseDTO patientresponseDTO = new PatientresponseDTO();
        patientresponseDTO.setId(patient.getId());
        patientresponseDTO.setFirstName(patient.getFirstName());
        patientresponseDTO.setLastName(patient.getLastName());
        patientresponseDTO.setEmail(patient.getEmail());
        patientresponseDTO.setPhoneNumber(patient.getPhoneNumber());
        patientresponseDTO.setDateOfBirth(patient.getDateOfBirth());
        patientresponseDTO.setGender(patient.getGender());
        patientresponseDTO.setAddress(patient.getAddress());
        return patientresponseDTO;
    }
}
