package sn.l3gl.banque.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class TransactionResponse {
    private final Long id;
    private final String type;
    private final long montant;
    private final LocalDate date;
}
