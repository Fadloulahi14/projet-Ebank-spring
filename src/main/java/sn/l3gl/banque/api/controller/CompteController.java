package sn.l3gl.banque.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.l3gl.banque.api.dto.CompteDetailResponse;
import sn.l3gl.banque.api.dto.CompteResponse;
import sn.l3gl.banque.api.dto.CreateCompteRequest;
import sn.l3gl.banque.api.dto.CreateCompteResponse;
import sn.l3gl.banque.api.dto.TransactionRequest;
import sn.l3gl.banque.api.dto.TransactionResponse;
import sn.l3gl.banque.api.helper.CompteHelper;
import sn.l3gl.banque.api.wrapper.ApiResponse;

import java.net.URI;
import java.util.List;

@RequestMapping("/api/comptes")
@RestController
@RequiredArgsConstructor
@Tag(name = "Comptes")
public class CompteController {

    private final CompteHelper compteHelper;

    @PostMapping
    @Operation(summary = "Creer un compte et son client")
    public ResponseEntity<ApiResponse<CreateCompteResponse>> saveCompte(@Valid @RequestBody CreateCompteRequest compte) {
        CreateCompteResponse response = compteHelper.createCompte(compte);
        URI uri = URI.create("/api/comptes/" + response.getId());
        return ResponseEntity.created(uri).body(ApiResponse.success("Compte cree avec succes", response));
    }

    @GetMapping("/client/{clientId}")
    @Operation(summary = "Lister les comptes d'un client")
    public ResponseEntity<ApiResponse<List<CompteResponse>>> findByClientId(@PathVariable Long clientId) {
        return ResponseEntity.ok(ApiResponse.success("Comptes recupes avec succes", compteHelper.getComptesByClientId(clientId)));
    }

    @GetMapping("/numero/{numero}")
    @Operation(summary = "Details d'un compte par son numero")
    public ResponseEntity<ApiResponse<CompteDetailResponse>> findByNumero(@PathVariable String numero) {
        return ResponseEntity.ok(ApiResponse.success("Compte recupere avec succes", compteHelper.getCompteByNumero(numero)));
    }

    @GetMapping("/{compteId}")
    @Operation(summary = "Details d'un compte par son id")
    public ResponseEntity<ApiResponse<CompteDetailResponse>> findById(@PathVariable Long compteId) {
        return ResponseEntity.ok(ApiResponse.success("Compte recupere avec succes", compteHelper.getCompteById(compteId)));
    }

    @GetMapping("/{compteId}/transactions")
    @Operation(summary = "Historique des transactions d'un compte")
    public ResponseEntity<ApiResponse<List<TransactionResponse>>> getTransactions(@PathVariable Long compteId) {
        return ResponseEntity.ok(ApiResponse.success("Transactions recuperees avec succes",
                compteHelper.getTransactions(compteId)));
    }

    @PostMapping("/{compteId}/transactions")
    @Operation(summary = "Effectuer une transaction (DEPOT min 10000 | RETRAIT solde >= -50000)")
    public ResponseEntity<ApiResponse<CompteDetailResponse>> createTransaction(
            @PathVariable Long compteId,
            @Valid @RequestBody TransactionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Transaction effectuee avec succes", compteHelper.createTransaction(compteId, request)));
    }
}
