package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    Reservation ajouterReservation(Reservation r);
    Reservation updateReservation(Reservation r);
    void deleteReservation(Long id);
    Reservation getReservation(Long id);
    List<Reservation> getReservations();

    // ===== Chap 11 : Keywords =====
    List<Reservation> getReservationsDebutApres(LocalDate date);  // 14
    List<Reservation> getReservationsFinAvant(LocalDate date);    // 15
}