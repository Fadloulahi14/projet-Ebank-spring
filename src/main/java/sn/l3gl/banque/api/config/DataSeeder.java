package sn.l3gl.banque.api.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import sn.l3gl.banque.api.model.AppUser;
import sn.l3gl.banque.api.model.Client;
import sn.l3gl.banque.api.model.Compte;
import sn.l3gl.banque.api.model.Role;
import sn.l3gl.banque.api.model.Transaction;
import sn.l3gl.banque.api.model.Type;
import sn.l3gl.banque.api.repository.AppUserRepository;
import sn.l3gl.banque.api.repository.ClientRepository;
import sn.l3gl.banque.api.repository.CompteRepository;
import sn.l3gl.banque.api.repository.TransactionRepository;
import sn.l3gl.banque.api.repository.TypeRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final CompteRepository compteRepository;
    private final TransactionRepository transactionRepository;
    private final TypeRepository typeRepository;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // ── Utilisateurs ─────────────────────────────────────────
        if (!appUserRepository.existsByUsername("admin")) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRoles(Set.of(Role.ROLE_ADMIN));
            appUserRepository.save(admin);

            AppUser user = new AppUser();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRoles(Set.of(Role.ROLE_USER));
            appUserRepository.save(user);

            log.info("✅ Utilisateurs crees : admin / user");
        }

        // Vérifier si les données existent déjà
        if (clientRepository.count() > 0) {
            log.info("✅ Données déjà présentes, seed ignoré");
            return;
        }

        // ── Types de transaction ──────────────────────────────────
        Type depot = new Type();
        depot.setLibelle("DEPOT");

        Type retrait = new Type();
        retrait.setLibelle("RETRAIT");

        typeRepository.saveAll(List.of(depot, retrait));

        // ── Clients ───────────────────────────────────────────────
        Client awa = new Client();
        awa.setNumPiece("SN-001-AWA");
        awa.setPrenom("Awa");
        awa.setNom("Diop");
        awa.setAdresse("Dakar, Plateau");
        awa.setDateNaissance(LocalDate.of(1990, 3, 15));
        awa.setTelephone("771234001");

        Client moussa = new Client();
        moussa.setNumPiece("SN-002-MOU");
        moussa.setPrenom("Moussa");
        moussa.setNom("Ndiaye");
        moussa.setAdresse("Thiès, Centre");
        moussa.setDateNaissance(LocalDate.of(1985, 7, 22));
        moussa.setTelephone("772345002");

        Client fatou = new Client();
        fatou.setNumPiece("SN-003-FAT");
        fatou.setPrenom("Fatou");
        fatou.setNom("Sarr");
        fatou.setAdresse("Saint-Louis, Nord");
        fatou.setDateNaissance(LocalDate.of(1995, 11, 8));
        fatou.setTelephone("763456003");

        clientRepository.saveAll(List.of(awa, moussa, fatou));

        // ── Comptes ───────────────────────────────────────────────
        Compte cptAwa1 = new Compte();
        cptAwa1.setNumero("CPT-2024-001");
        cptAwa1.setSolde(100_000L);
        cptAwa1.setDateCreation(LocalDate.of(2024, 1, 10));
        cptAwa1.setClient(awa);

        Compte cptAwa2 = new Compte();
        cptAwa2.setNumero("CPT-2024-002");
        cptAwa2.setSolde(25_000L);
        cptAwa2.setDateCreation(LocalDate.of(2024, 3, 5));
        cptAwa2.setClient(awa);

        Compte cptMoussa = new Compte();
        cptMoussa.setNumero("CPT-2024-003");
        cptMoussa.setSolde(60_000L);
        cptMoussa.setDateCreation(LocalDate.of(2024, 2, 20));
        cptMoussa.setClient(moussa);

        Compte cptFatou1 = new Compte();
        cptFatou1.setNumero("CPT-2024-004");
        cptFatou1.setSolde(-20_000L);
        cptFatou1.setDateCreation(LocalDate.of(2024, 4, 1));
        cptFatou1.setClient(fatou);

        Compte cptFatou2 = new Compte();
        cptFatou2.setNumero("CPT-2024-005");
        cptFatou2.setSolde(0L);
        cptFatou2.setDateCreation(LocalDate.of(2024, 6, 15));
        cptFatou2.setClient(fatou);

        compteRepository.saveAll(List.of(cptAwa1, cptAwa2, cptMoussa, cptFatou1, cptFatou2));

        // ── Transactions historiques ──────────────────────────────
        Transaction t1 = new Transaction();
        t1.setMontant("50000");
        t1.setDate(LocalDate.of(2024, 1, 15));
        t1.setType(depot);
        t1.setCompte(cptAwa1);

        Transaction t2 = new Transaction();
        t2.setMontant("20000");
        t2.setDate(LocalDate.of(2024, 2, 3));
        t2.setType(retrait);
        t2.setCompte(cptAwa1);

        Transaction t3 = new Transaction();
        t3.setMontant("30000");
        t3.setDate(LocalDate.of(2024, 2, 25));
        t3.setType(depot);
        t3.setCompte(cptMoussa);

        Transaction t4 = new Transaction();
        t4.setMontant("10000");
        t4.setDate(LocalDate.of(2024, 3, 10));
        t4.setType(retrait);
        t4.setCompte(cptAwa2);

        Transaction t5 = new Transaction();
        t5.setMontant("15000");
        t5.setDate(LocalDate.of(2024, 4, 5));
        t5.setType(depot);
        t5.setCompte(cptFatou1);

        Transaction t6 = new Transaction();
        t6.setMontant("35000");
        t6.setDate(LocalDate.of(2024, 4, 10));
        t6.setType(retrait);
        t6.setCompte(cptFatou1);

        Transaction t7 = new Transaction();
        t7.setMontant("60000");
        t7.setDate(LocalDate.of(2024, 5, 1));
        t7.setType(depot);
        t7.setCompte(cptMoussa);

        transactionRepository.saveAll(List.of(t1, t2, t3, t4, t5, t6, t7));

        log.info("🌱 Seed exécuté : {} clients, {} comptes, {} transactions créés",
                clientRepository.count(),
                compteRepository.count(),
                transactionRepository.count());
    }
}
