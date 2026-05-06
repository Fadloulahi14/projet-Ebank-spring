package sn.l3gl.banque.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.l3gl.banque.api.exception.ResourceNotFoundException;
import sn.l3gl.banque.api.exception.TransactionBusinessException;
import sn.l3gl.banque.api.model.Client;
import sn.l3gl.banque.api.repository.ClientRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Client getClientById(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable avec l'id " + id));
    }

    public Client updateClient(Long id, Client updated) {
        Client existing = getClientById(id);

        if (!existing.getNumPiece().equals(updated.getNumPiece())) {
            clientRepository.findByNumPiece(updated.getNumPiece()).ifPresent(c -> {
                throw new TransactionBusinessException("Un client existe deja avec la piece " + updated.getNumPiece());
            });
        }
        if (!existing.getTelephone().equals(updated.getTelephone())) {
            clientRepository.findByTelephone(updated.getTelephone()).ifPresent(c -> {
                throw new TransactionBusinessException("Un client existe deja avec le telephone " + updated.getTelephone());
            });
        }

        existing.setPrenom(updated.getPrenom());
        existing.setNom(updated.getNom());
        existing.setAdresse(updated.getAdresse());
        existing.setDateNaissance(updated.getDateNaissance());
        existing.setTelephone(updated.getTelephone());
        existing.setNumPiece(updated.getNumPiece());

        return clientRepository.save(existing);
    }

    public void deleteClient(Long id) {
        Client client = getClientById(id);
        clientRepository.delete(client);
    }
}
