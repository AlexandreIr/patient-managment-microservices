package tech.afsilva.patientservice.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.afsilva.patientservice.dtos.PatientRequestDto;
import tech.afsilva.patientservice.dtos.PatientresponseDTO;
import tech.afsilva.patientservice.services.PatientService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/patients")
@Tag(name = "Patient", description = "API for patient management")
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    @Operation(summary = "Create a new patient")
    public ResponseEntity<Void> createPatient(
            @RequestBody @Valid PatientRequestDto patient
    ) {
        patientService.createPatient(patient);
        return ResponseEntity.created(null).build();
    }

    @GetMapping
    @Operation(summary = "Get all patients")
    public ResponseEntity<List<PatientresponseDTO>> getPatients(){
        return ResponseEntity.ok(patientService.getPatients());
    }

    @GetMapping("/{patientId}")
    @Operation(summary = "Get patient by id")
    public ResponseEntity<PatientresponseDTO> getPatientById(@PathVariable String patientId){
        return ResponseEntity.ok(patientService.getPatients().stream()
                .filter(patient ->
                        patient.getId().equals(patientId))
                        .findFirst().orElse(null));
    }

    @PutMapping("/{patientId}")
    @Operation(summary = "Update patient by id")
    public ResponseEntity<PatientresponseDTO> updatePatient(@PathVariable String patientId, @RequestBody PatientRequestDto patientUpdate){
        return ResponseEntity.ok(patientService.updatePatient(patientId, patientUpdate));
    }

    @DeleteMapping("/{patientId}")
    @Operation(summary = "Delete patient by id")
    public ResponseEntity<String> deletePatient(@PathVariable String patientId){
        return ResponseEntity.ok(patientService.deletePatient(patientId));
    }
}
