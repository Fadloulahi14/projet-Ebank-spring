package sn.l3gl.banque.api.helper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import sn.l3gl.banque.api.dto.CompteDetailResponse;
import sn.l3gl.banque.api.dto.CompteResponse;
import sn.l3gl.banque.api.dto.CreateCompteRequest;
import sn.l3gl.banque.api.dto.CreateCompteResponse;
import sn.l3gl.banque.api.dto.TransactionRequest;
import sn.l3gl.banque.api.dto.TransactionResponse;
import sn.l3gl.banque.api.mapper.ClientMapper;
import sn.l3gl.banque.api.mapper.CompteMapper;
import sn.l3gl.banque.api.mapper.TransactionMapper;
import sn.l3gl.banque.api.model.Client;
import sn.l3gl.banque.api.model.Compte;
import sn.l3gl.banque.api.model.Transaction;
import sn.l3gl.banque.api.service.CompteService;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CompteHelper {

    private final CompteService compteService;
    private final CompteMapper compteMapper;
    private final ClientMapper clientMapper;
    private final TransactionMapper transactionMapper;

    public CreateCompteResponse createCompte(CreateCompteRequest request) {
        Compte compteToCreate = new Compte();
        compteToCreate.setNumero(request.getNumCompte());
        compteToCreate.setSolde(request.getSolde());
        compteToCreate.setDateCreation(request.getDateCreation());

        Client client = clientMapper.toClient(request);

        Compte savedCompte = compteService.createCompte(compteToCreate, client);

        return compteMapper.toCreateCompteResponse(savedCompte);
    }

    public List<CompteResponse> getComptesByClientId(Long clientId) {
        List<Compte> comptes = compteService.getComptesByClientId(clientId);
        return compteMapper.toCompteResponseList(comptes);
    }

    public CompteDetailResponse getCompteByNumero(String numero) {
        Compte compte = compteService.getCompteByNumero(numero);
        return buildCompteDetailResponse(compte);
    }

    public CompteDetailResponse getCompteById(Long compteId) {
        Compte compte = compteService.getCompteById(compteId);
        return buildCompteDetailResponse(compte);
    }

    public CompteDetailResponse createTransaction(Long compteId, TransactionRequest request) {
        Compte compte = compteService.createTransaction(compteId, request.getMontant(), request.getType());
        return buildCompteDetailResponse(compte);
    }

    public List<TransactionResponse> getTransactions(Long compteId) {
        compteService.getCompteById(compteId);
        return transactionMapper.toTransactionResponseList(
                compteService.getTransactionsByCompteId(compteId));
    }

    private CompteDetailResponse buildCompteDetailResponse(Compte compte) {
        CompteDetailResponse response = compteMapper.toCompteDetailResponse(compte);
        List<Transaction> transactions = compteService.getTransactionsByCompteId(compte.getId());
        response.setTransactions(transactionMapper.toTransactionResponseList(transactions));
        return response;
    }
}
