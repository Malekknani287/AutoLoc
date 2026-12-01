package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.CategorieVehicule;
import tn.esprit.malekknani4ssa3.entities.Vehicule;

import java.math.BigDecimal;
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

    // ===== Chap 11 : Keywords =====
    List<Vehicule> getVehiculesByMarque(String marque);                                    // 1

    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);                   // 2

    List<Vehicule> getVehiculesDisponibles();                                              // 3

    List<Vehicule> getVehiculesByMarqueContenant(String marque);                           // 5

    List<Vehicule> getVehiculesByModeleCommencantPar(String modele);                       // 6

    List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif);                          // 8

    List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif);                          // 9

    List<Vehicule> getVehiculesTarifSuperieurOuEgalA(BigDecimal tarif);                    // 10

    List<Vehicule> getVehiculesDisponiblesByMarque(String marque);                         // 11

    List<Vehicule> getVehiculesSuvOuBerline();                                             // 12

    List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif); // 13

    List<Vehicule> getVehiculesDisponiblesTriesParTarifAsc();                              // 17

    List<Vehicule> getVehiculesTriesParTarifDesc();                                        // 18
}