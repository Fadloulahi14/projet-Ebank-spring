package sn.l3gl.banque.api.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.l3gl.banque.api.exception.DuplicateCompteNumeroException;
import sn.l3gl.banque.api.exception.InsufficientFundsException;
import sn.l3gl.banque.api.exception.InvalidTransactionTypeException;
import sn.l3gl.banque.api.exception.MinimumDepositException;
import sn.l3gl.banque.api.exception.ResourceNotFoundException;
import sn.l3gl.banque.api.exception.TransactionBusinessException;
import sn.l3gl.banque.api.model.Client;
import sn.l3gl.banque.api.model.Compte;
import sn.l3gl.banque.api.model.Transaction;
import sn.l3gl.banque.api.model.Type;
import sn.l3gl.banque.api.repository.ClientRepository;
import sn.l3gl.banque.api.repository.CompteRepository;
import sn.l3gl.banque.api.repository.TransactionRepository;
import sn.l3gl.banque.api.repository.TypeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompteService {

    private static final long MINIMUM_DEPOSIT = 10_000L;
    private static final long AUTHORIZED_OVERDRAFT = -50_000L;

    private final CompteRepository compteRepository;
    private final ClientRepository clientRepository;
    private final TransactionRepository transactionRepository;
    private final TypeRepository typeRepository;

    @Transactional
    public Compte createCompte(Compte compte, Client clientRequest) {
        if (compteRepository.existsByNumero(compte.getNumero())) {
            throw new DuplicateCompteNumeroException("Un compte avec ce numero existe deja : " + compte.getNumero());
        }
        if (compte.getSolde() < MINIMUM_DEPOSIT) {
            throw new MinimumDepositException("Le depot initial minimum est de " + MINIMUM_DEPOSIT);
        }

        Client client = createOrGetClient(clientRequest);
        compte.setClient(client);

        Compte savedCompte = compteRepository.save(compte);
        saveTransaction(savedCompte, compte.getSolde(), "DEPOT", compte.getDateCreation());

        return savedCompte;
    }

    public List<Compte> getComptesByClientId(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable avec l'id " + clientId));

        return compteRepository.findByClientIdOrderByIdAsc(client.getId());
    }

    public Compte getCompteByNumero(String numero) {
        return compteRepository.findByNumero(numero)
                .orElseThrow(() -> new ResourceNotFoundException("Compte introuvable avec le numero " + numero));
    }

    public Compte getCompteById(Long compteId) {
        return compteRepository.findById(compteId)
                .orElseThrow(() -> new ResourceNotFoundException("Compte introuvable avec l'id " + compteId));
    }

    @Transactional
    public Compte createTransaction(Long compteId, long montant, String typeLibelle) {
        Compte compte = getCompteById(compteId);
        String type = normalizeTransactionType(typeLibelle);

        if ("DEPOT".equals(type) && montant < MINIMUM_DEPOSIT) {
            throw new MinimumDepositException("Le depot minimum est de " + MINIMUM_DEPOSIT);
        }
        if ("RETRAIT".equals(type)) {
            long nouveauSolde = compte.getSolde() - montant;
            if (compte.getSolde() <= AUTHORIZED_OVERDRAFT || nouveauSolde < AUTHORIZED_OVERDRAFT) {
                throw new InsufficientFundsException(
                        "Retrait refuse : le solde apres retrait doit rester superieur ou egal a " + AUTHORIZED_OVERDRAFT);
            }
            compte.setSolde(nouveauSolde);
        } else if ("DEPOT".equals(type)) {
            compte.setSolde(compte.getSolde() + montant);
        } else {
            throw new InvalidTransactionTypeException("Type de transaction non supporte : " + typeLibelle);
        }

        Compte savedCompte = compteRepository.save(compte);
        saveTransaction(savedCompte, montant, type, LocalDate.now());
        return savedCompte;
    }

    private Client createOrGetClient(Client request) {
        if (clientRepository.findByNumPiece(request.getNumPiece()).isPresent()) {
            throw new TransactionBusinessException("Un client existe deja avec la piece " + request.getNumPiece());
        }
        if (clientRepository.findByTelephone(request.getTelephone()).isPresent()) {
            throw new TransactionBusinessException("Un client existe deja avec le telephone " + request.getTelephone());
        }

        return clientRepository.save(request);
    }

    private void saveTransaction(Compte compte, long montant, String typeLibelle, LocalDate date) {
        Type type = typeRepository.findByLibelleIgnoreCase(typeLibelle)
                .orElseGet(() -> {
                    Type newType = new Type();
                    newType.setLibelle(typeLibelle);
                    return typeRepository.save(newType);
                });

        Transaction transaction = new Transaction();
        transaction.setCompte(compte);
        transaction.setType(type);
        transaction.setDate(date);
        transaction.setMontant(String.valueOf(montant));
        transactionRepository.save(transaction);
    }

    private String normalizeTransactionType(String type) {
        if (type == null) {
            throw new InvalidTransactionTypeException("Le type de transaction est obligatoire");
        }
        return type.trim().toUpperCase();
    }
    
    public List<Transaction> getTransactionsByCompteId(Long compteId) {
        return transactionRepository.findByCompteIdOrderByDateDescIdDesc(compteId);
    }
}
