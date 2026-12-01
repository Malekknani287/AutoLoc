package tn.esprit.malekknani4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.malekknani4ssa3.entities.Reservation;
import tn.esprit.malekknani4ssa3.repositories.ReservationRepository;
import tn.esprit.malekknani4ssa3.services.interfaces.IReservationService;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Service
public class ReservationServiceImpl implements IReservationService {

    ReservationRepository reservationRepository;

    @Override
    public Reservation ajouterReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public Reservation updateReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void deleteReservation(Long id) {
        reservationRepository.deleteById(id);
    }

    @Override
    public Reservation getReservation(Long id) {
        return reservationRepository.findById(id).get();
    }

    @Override
    public List<Reservation> getReservations() {
        return reservationRepository.findAll();
    }

    // ===== Chap 11 : Keywords =====

    // 14
    @Override
    public List<Reservation> getReservationsDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    // 15
    @Override
    public List<Reservation> getReservationsFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
}