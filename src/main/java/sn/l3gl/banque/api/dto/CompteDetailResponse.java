package sn.l3gl.banque.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class CompteDetailResponse {
    private final Long id;
    private final String numero;
    private final long solde;
    private final LocalDate dateCreation;
    private final ClientResponse client;
    private List<TransactionResponse> transactions;
}
