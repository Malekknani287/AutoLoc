package tn.esprit.malekknani4ssa3.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.malekknani4ssa3.entities.Agence;
import tn.esprit.malekknani4ssa3.entities.Reservation;

import java.time.LocalDate;
import java.util.List;


public interface ReservationRepository extends JpaRepository <Reservation, Long> {

    // 14. Reservations dont la date de debut est posterieure a une date
    List<Reservation> findByDateDebutAfter(LocalDate date);

    // 15. Reservations dont la date de fin est anterieure a une date
    List<Reservation> findByDateFinBefore(LocalDate date);
}
