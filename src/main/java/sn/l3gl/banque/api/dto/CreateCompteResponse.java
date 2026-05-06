package sn.l3gl.banque.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class CreateCompteResponse {
    private final Long id;
    private final String numero;
    private final long solde;
    private final LocalDate dateCreation;
    private final Long clientId;
}
