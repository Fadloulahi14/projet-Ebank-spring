package sn.l3gl.banque.api.exception;

public class DuplicateCompteNumeroException extends RuntimeException {
    public DuplicateCompteNumeroException(String message) {
        super(message);
    }
}
