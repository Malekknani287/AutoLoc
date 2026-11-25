package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Vehicule;
import java.util.List;

public interface IVehiculeService {

    Vehicule ajouterVehicule(Vehicule v);

    Vehicule updateVehicule(Vehicule v);

    void deleteVehicule(Long id);

    Vehicule getVehicule(Long id);

    List<Vehicule> getVehicules();

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}