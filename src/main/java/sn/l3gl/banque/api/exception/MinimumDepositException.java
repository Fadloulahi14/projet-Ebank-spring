package sn.l3gl.banque.api.exception;

public class MinimumDepositException extends RuntimeException {
    public MinimumDepositException(String message) {
        super(message);
    }
}
