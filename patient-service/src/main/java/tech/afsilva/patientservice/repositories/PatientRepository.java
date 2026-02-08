package tech.afsilva.patientservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.afsilva.patientservice.model.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, String> {

    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, String patientId);
    boolean existsByFirstNameAndLastName(String firstName, String lastName);
}
