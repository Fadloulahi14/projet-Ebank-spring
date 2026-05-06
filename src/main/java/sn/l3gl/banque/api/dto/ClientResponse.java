package sn.l3gl.banque.api.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
public class ClientResponse {
    private final Long id;
    private final String prenom;
    private final String nom;
    private final String telephone;
    private final String adresse;
    private final String numPiece;
    private final LocalDate dateNaissance;
}
