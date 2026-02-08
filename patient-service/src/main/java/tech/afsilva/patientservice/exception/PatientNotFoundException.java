package tech.afsilva.patientservice.exception;

public class PatientNotFoundException extends RuntimeException {
    public PatientNotFoundException(String message, String patientId) {
        super(message);
    }
}
