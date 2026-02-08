package tech.afsilva.patientservice.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.afsilva.patientservice.dtos.PatientRequestDto;
import tech.afsilva.patientservice.dtos.PatientresponseDTO;
import tech.afsilva.patientservice.exception.EmailAlreadyExistsException;
import tech.afsilva.patientservice.exception.FirstAndLastNameExistsException;
import tech.afsilva.patientservice.exception.PatientNotFoundException;
import tech.afsilva.patientservice.grpc.BillingServiceGrpcClient;
import tech.afsilva.patientservice.mappers.PatientMapper;
import tech.afsilva.patientservice.model.Patient;
import tech.afsilva.patientservice.repositories.PatientRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;
    private final BillingServiceGrpcClient billingServiceGrpcClient;

    public void createPatient(PatientRequestDto patientDTO) {

        if(patientRepository.existsByEmail(patientDTO.email())){
            throw new EmailAlreadyExistsException("Patient "+
                    patientDTO.email()+ " already exists.");
        }

        if(patientRepository.existsByFirstNameAndLastName(patientDTO.firstName(), patientDTO.lastName())){
            throw new FirstAndLastNameExistsException("Patient " +patientDTO.firstName()
                +" "+patientDTO.lastName()+" already exists.");
        }

        var patient = patientMapper.toPatient(patientDTO);
        patient.setRegistrationDate(LocalDateTime.now());
        patient.setUpdatedDate(LocalDateTime.now());
        patientRepository.save(patient);

        billingServiceGrpcClient.createBillingAccount(patient.getId(),
                patient.getFirstName(), patient.getEmail());
    }

    public List<PatientresponseDTO> getPatients() {
        var patients = patientRepository.findAll();
        return patients.stream()
                .map(patientMapper::toResponseDTO).toList();
    }

    public PatientresponseDTO updatePatient(String patientId, PatientRequestDto patientUpdate){
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(()-> new PatientNotFoundException("Patient not found for id: ",patientId));
        if(patientRepository.existsByEmailAndIdNot(patientUpdate.email(), patientId)){
            throw new EmailAlreadyExistsException("Patient "+
                    patientUpdate.email()+ " already exists.");
        }
        Patient patientUpdates = patientMapper.toPatient(patientUpdate);
        patient.setFirstName(patientUpdates.getFirstName());
        patient.setLastName(patientUpdates.getLastName());
        patient.setUpdatedDate(LocalDateTime.now());
        patient.setEmail(patientUpdates.getEmail());
        patient.setPhoneNumber(patientUpdates.getPhoneNumber());
        patient.setDateOfBirth(patientUpdates.getDateOfBirth());
        patient.setGender(patientUpdates.getGender());
        patient.setAddress(patientUpdates.getAddress());
        return patientMapper.toResponseDTO(patientRepository.save(patient));
    }

    public String deletePatient(String patientId){
        if(!patientRepository.existsById(patientId)){
            throw new PatientNotFoundException("Patient not found for id: ",patientId);
        }
        patientRepository.deleteById(patientId);
        return "Patient deleted successfully";
    }
}
