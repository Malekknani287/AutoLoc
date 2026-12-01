package tn.esprit.malekknani4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.malekknani4ssa3.entities.Agence;
import tn.esprit.malekknani4ssa3.entities.CategorieVehicule;
import tn.esprit.malekknani4ssa3.entities.Equipement;
import tn.esprit.malekknani4ssa3.entities.StatutVehicule;
import tn.esprit.malekknani4ssa3.entities.Vehicule;
import tn.esprit.malekknani4ssa3.repositories.AgenceRepository;
import tn.esprit.malekknani4ssa3.repositories.EquipementRepository;
import tn.esprit.malekknani4ssa3.repositories.VehiculeRepository;
import tn.esprit.malekknani4ssa3.services.interfaces.IVehiculeService;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

@AllArgsConstructor
@Service
public class VehiculeServiceImpl implements IVehiculeService {

    VehiculeRepository vehiculeRepository;
    AgenceRepository agenceRepository;
    EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public Vehicule updateVehicule(Vehicule v) {
        return vehiculeRepository.save(v);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public Vehicule getVehicule(Long id) {
        return vehiculeRepository.findById(id).get();
    }

    @Override
    public List<Vehicule> getVehicules() {
        return vehiculeRepository.findAll();
    }

    // 1. Affecter véhicule à agence
    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + idVehicule));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new RuntimeException("Agence introuvable : " + idAgence));

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // 2. Affecter équipement à véhicule
    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + idVehicule));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + idEquipement));

        if (vehicule.getEquipements() == null) {
            vehicule.setEquipements(new HashSet<>());
        }

        vehicule.getEquipements().add(equipement);

        return vehiculeRepository.save(vehicule);
    }

    // 3. Désaffecter équipement de véhicule
    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable : " + idVehicule));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable : " + idEquipement));

        if (vehicule.getEquipements() != null) {
            vehicule.getEquipements().remove(equipement);
        }

        return vehiculeRepository.save(vehicule);
    }

    // ===== Chap 11 : Keywords =====

    // 1
    @Override
    public List<Vehicule> getVehiculesByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque);
    }

    // 2
    @Override
    public List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    // 3
    @Override
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeRepository.findByStatut(StatutVehicule.DISPONIBLE);
    }

    // 5
    @Override
    public List<Vehicule> getVehiculesByMarqueContenant(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque);
    }

    // 6
    @Override
    public List<Vehicule> getVehiculesByModeleCommencantPar(String modele) {
        return vehiculeRepository.findByModeleStartingWith(modele);
    }

    // 8
    @Override
    public List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarif);
    }

    // 9
    @Override
    public List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierLessThan(tarif);
    }

    // 10
    @Override
    public List<Vehicule> getVehiculesTarifSuperieurOuEgalA(BigDecimal tarif) {
        return vehiculeRepository.findByTarifJournalierGreaterThanEqual(tarif);
    }

    // 11
    @Override
    public List<Vehicule> getVehiculesDisponiblesByMarque(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE);
    }

    // 12
    @Override
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE);
    }

    // 13
    @Override
    public List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif) {
        return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, tarif);
    }

    // 17
    @Override
    public List<Vehicule> getVehiculesDisponiblesTriesParTarifAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE);
    }

    // 18
    @Override
    public List<Vehicule> getVehiculesTriesParTarifDesc() {
        return vehiculeRepository.findAllByOrderByTarifJournalierDesc();
    }
}