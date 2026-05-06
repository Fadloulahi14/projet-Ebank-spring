package sn.l3gl.banque.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Schema(name = "UpdateClientRequest", description = "Requete de modification d'un client")
public class UpdateClientRequest {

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
