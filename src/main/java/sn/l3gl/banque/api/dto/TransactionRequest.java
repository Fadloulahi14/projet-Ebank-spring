package sn.l3gl.banque.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(name = "TransactionRequest", description = """
        Requete de transaction. Contraintes :
        - DEPOT  : montant minimum 10 000
        - RETRAIT : le solde ne peut pas descendre en dessous de -50 000
        """)
public class TransactionRequest {

    @NotBlank(message = "Le type de transaction est obligatoire")
    @Schema(description = "Type de transaction", allowableValues = {"DEPOT", "RETRAIT"}, example = "DEPOT")
    private String type;

    @Min(value = 1, message = "Le montant doit etre strictement positif")
    @Schema(description = "Montant de la transaction (DEPOT min 10 000)", example = "15000", minimum = "1")
    private long montant;
}
