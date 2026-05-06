package sn.l3gl.banque.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
@Schema(name = "CreateCompteRequest", description = "Requete de creation de compte avec creation du client")
public class CreateCompteRequest {
    @NotBlank(message = "Numero de compte obligatoire !")
    @Schema(example = "CPT-2026-001")
    private String numCompte;

    @Min(value = 10000, message = "Le montant initial doit etre minimum 10000 !")
    @Schema(example = "10000", minimum = "10000")
    private int solde;

    @NotNull(message = "date de creation obligatoire !")
    @Schema(example = "2026-04-29")
    private LocalDate dateCreation;

    @NotBlank(message = "Prenom obligatoire !")
    @Schema(example = "Alioune")
    private String prenom;

    @NotBlank(message = "Nom obligatoire !")
    @Schema(example = "Ndiaye")
    private String nom;

    @NotBlank(message = "Telephone obligatoire !")
    @Schema(example = "771234567")
    private String telephone;

    @Schema(example = "Dakar")
    private String adresse;

    @NotBlank(message = "Numero de piece obligatoire !")
    @Schema(example = "CNI123456")
    private String numPiece;

    @NotNull(message = "Date de naissance obligatoire !")
    @Schema(example = "1998-06-15")
    private LocalDate dateNaissance;
}
