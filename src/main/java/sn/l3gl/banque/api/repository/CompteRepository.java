package sn.l3gl.banque.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.l3gl.banque.api.model.Compte;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompteRepository extends JpaRepository<Compte, Long> {
    List<Compte> findByClientIdOrderByIdAsc(Long clientId);
    Optional<Compte> findByNumero(String numero);
    boolean existsByNumero(String numero);
}
