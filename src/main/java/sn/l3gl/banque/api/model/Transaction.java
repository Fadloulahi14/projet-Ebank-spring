package sn.l3gl.banque.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String montant;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    @Schema(hidden = true)
    @ManyToOne
    @JoinColumn(name = "type_id")
    private Type type;

    @Schema(hidden = true)
    @ManyToOne
    @JoinColumn(name = "compte_id")
    private Compte compte;
}
