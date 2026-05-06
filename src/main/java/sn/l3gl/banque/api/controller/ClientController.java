package sn.l3gl.banque.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.l3gl.banque.api.dto.ClientResponse;
import sn.l3gl.banque.api.dto.UpdateClientRequest;
import sn.l3gl.banque.api.mapper.ClientMapper;
import sn.l3gl.banque.api.model.Client;
import sn.l3gl.banque.api.service.ClientService;
import sn.l3gl.banque.api.wrapper.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@Tag(name = "Clients")
public class ClientController {

    private final ClientService clientService;
    private final ClientMapper clientMapper;

    @GetMapping
    @Operation(summary = "Lister tous les clients")
    public ResponseEntity<ApiResponse<List<ClientResponse>>> findAll() {
        List<ClientResponse> clients = clientService.getAllClients().stream()
                .map(clientMapper::toClientResponse)
                .toList();
        return ResponseEntity.ok(ApiResponse.success("Clients recuperes avec succes", clients));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtenir un client par son id")
    public ResponseEntity<ApiResponse<ClientResponse>> findById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Client recupere avec succes",
                clientMapper.toClientResponse(clientService.getClientById(id))));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un client")
    public ResponseEntity<ApiResponse<ClientResponse>> update(@PathVariable Long id,
                                                              @Valid @RequestBody UpdateClientRequest request) {
        Client updated = clientMapper.toClientFromUpdate(request);
        return ResponseEntity.ok(ApiResponse.success("Client modifie avec succes",
                clientMapper.toClientResponse(clientService.updateClient(id, updated))));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un client")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        clientService.deleteClient(id);
        return ResponseEntity.ok(ApiResponse.success("Client supprime avec succes", null));
    }
}
