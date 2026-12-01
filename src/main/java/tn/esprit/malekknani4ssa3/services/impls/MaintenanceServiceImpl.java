package tn.esprit.malekknani4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.malekknani4ssa3.entities.Maintenance;
import tn.esprit.malekknani4ssa3.repositories.MaintenanceRepository;
import tn.esprit.malekknani4ssa3.services.interfaces.IMaintenanceService;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@Service
public class MaintenanceServiceImpl implements IMaintenanceService {

    MaintenanceRepository maintenanceRepository;

    @Override
    public Maintenance ajouterMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public Maintenance updateMaintenance(Maintenance m) {
        return maintenanceRepository.save(m);
    }

    @Override
    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }

    @Override
    public Maintenance getMaintenance(Long id) {
        return maintenanceRepository.findById(id).get();
    }

    @Override
    public List<Maintenance> getMaintenances() {
        return maintenanceRepository.findAll();
    }

    // ===== Chap 11 : Keywords =====

    // 16
    @Override
    public List<Maintenance> getMaintenancesFinEntre(LocalDate date1, LocalDate date2) {
        return maintenanceRepository.findByDateFinBetween(date1, date2);
    }
}