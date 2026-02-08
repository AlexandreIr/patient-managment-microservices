package tech.afsilva.patientservice.exception;

public class FirstAndLastNameExistsException extends RuntimeException {
    public FirstAndLastNameExistsException(String message) {
        super(message);
    }
}
