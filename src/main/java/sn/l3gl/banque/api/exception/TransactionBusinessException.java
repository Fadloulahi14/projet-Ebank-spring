package sn.l3gl.banque.api.exception;

public class TransactionBusinessException extends RuntimeException {
    public TransactionBusinessException(String message) {
        super(message);
    }
}
