package tn.esprit.malekknani4ssa3.entities;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;

    private LocalDate dateDebut;
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    private StatutReservation statut;
    @ManyToOne
    @JsonIgnoreProperties("reservations")
    @ToString.Exclude
    private Client client;
    @ManyToOne
    private Vehicule vehicule;
    @OneToOne
    @JsonIgnoreProperties("reservation")
    @ToString.Exclude
    private Contrat contrat;
}