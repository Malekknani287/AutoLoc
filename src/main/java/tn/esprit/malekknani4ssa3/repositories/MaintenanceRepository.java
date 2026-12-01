package tn.esprit.malekknani4ssa3.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.malekknani4ssa3.entities.Agence;
import tn.esprit.malekknani4ssa3.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;


public interface MaintenanceRepository extends JpaRepository <Maintenance, Long> {

    // 16. Maintenances dont la date de fin est comprise entre deux dates
    List<Maintenance> findByDateFinBetween(LocalDate date1, LocalDate date2);
}
