package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Equipement;
import java.util.List;

public interface IEquipementService {
    Equipement ajouterEquipement(Equipement e);
    Equipement updateEquipement(Equipement e);
    void deleteEquipement(Long id);
    Equipement getEquipement(Long id);
    List<Equipement> getEquipements();
}