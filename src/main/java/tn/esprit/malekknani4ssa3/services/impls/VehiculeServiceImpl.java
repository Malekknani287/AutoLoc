package tn.esprit.malekknani4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.malekknani4ssa3.entities.Agence;
import tn.esprit.malekknani4ssa3.entities.Equipement;
import tn.esprit.malekknani4ssa3.entities.Vehicule;
import tn.esprit.malekknani4ssa3.repositories.AgenceRepository;
import tn.esprit.malekknani4ssa3.repositories.EquipementRepository;
import tn.esprit.malekknani4ssa3.repositories.VehiculeRepository;
import tn.esprit.malekknani4ssa3.services.interfaces.IVehiculeService;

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

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();

        Agence agence = agenceRepository.findById(idAgence).get();

        vehicule.setAgence(agence);

        return vehiculeRepository.save(vehicule);
    }

    // 2. Affecter équipement à véhicule
    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();

        Equipement equipement = equipementRepository.findById(idEquipement).get();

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

        Vehicule vehicule = vehiculeRepository.findById(idVehicule).get();

        Equipement equipement = equipementRepository.findById(idEquipement).get();

        vehicule.getEquipements().remove(equipement);

        return vehiculeRepository.save(vehicule);
    }
}