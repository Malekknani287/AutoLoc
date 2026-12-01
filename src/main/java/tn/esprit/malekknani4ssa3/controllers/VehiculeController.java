package tn.esprit.malekknani4ssa3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.malekknani4ssa3.entities.CategorieVehicule;
import tn.esprit.malekknani4ssa3.entities.Vehicule;
import tn.esprit.malekknani4ssa3.services.interfaces.IVehiculeService;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/vehicule")
public class VehiculeController {

    IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule v) {
        return vehiculeService.ajouterVehicule(v);
    }

    @PutMapping("/modifier")
    public Vehicule updateVehicule(@RequestBody Vehicule v) {
        return vehiculeService.updateVehicule(v);
    }

    @DeleteMapping("/supprimer/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping("/get/{id}")
    public Vehicule getVehicule(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @GetMapping("/getAll")
    public List<Vehicule> getVehicules() {
        return vehiculeService.getVehicules();
    }

    //
    @PutMapping("/affecter/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    //
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    //
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // ===== Chap 11 : Keywords =====

    // 1. Vehicules d'une marque precise
    @GetMapping("/byMarque/{marque}")
    public List<Vehicule> getVehiculesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    // 2. Vehicules d'une categorie donnee (CITADINE, BERLINE, SUV, UTILITAIRE)
    @GetMapping("/byCategorie/{categorie}")
    public List<Vehicule> getVehiculesByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    // 3. Vehicules DISPONIBLES
    @GetMapping("/disponibles")
    public List<Vehicule> getVehiculesDisponibles() {
        return vehiculeService.getVehiculesDisponibles();
    }

    // 5. Vehicules dont la marque contient une chaine
    @GetMapping("/marqueContient/{marque}")
    public List<Vehicule> getVehiculesByMarqueContenant(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarqueContenant(marque);
    }

    // 6. Vehicules dont le modele commence par une chaine
    @GetMapping("/modeleCommencePar/{modele}")
    public List<Vehicule> getVehiculesByModeleCommencantPar(@PathVariable String modele) {
        return vehiculeService.getVehiculesByModeleCommencantPar(modele);
    }

    // 8. Tarif > valeur (ex : 100)
    @GetMapping("/tarifSuperieur/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieurA(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurA(tarif);
    }

    // 9. Tarif < valeur (ex : 50)
    @GetMapping("/tarifInferieur/{tarif}")
    public List<Vehicule> getVehiculesTarifInferieurA(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieurA(tarif);
    }

    // 10. Tarif >= valeur (ex : 80)
    @GetMapping("/tarifSuperieurOuEgal/{tarif}")
    public List<Vehicule> getVehiculesTarifSuperieurOuEgalA(@PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgalA(tarif);
    }

    // 11. Marque donnee ET statut DISPONIBLE
    @GetMapping("/disponiblesByMarque/{marque}")
    public List<Vehicule> getVehiculesDisponiblesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesDisponiblesByMarque(marque);
    }

    // 12. Categorie SUV OU BERLINE
    @GetMapping("/suvOuBerline")
    public List<Vehicule> getVehiculesSuvOuBerline() {
        return vehiculeService.getVehiculesSuvOuBerline();
    }

    // 13. Marque donnee ET tarif < valeur (ex : 100)
    @GetMapping("/marqueEtTarifInferieur/{marque}/{tarif}")
    public List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(
            @PathVariable String marque,
            @PathVariable BigDecimal tarif) {
        return vehiculeService.getVehiculesByMarqueEtTarifInferieurA(marque, tarif);
    }

    // 17. Vehicules disponibles tries par tarif croissant
    @GetMapping("/disponiblesTriesTarifAsc")
    public List<Vehicule> getVehiculesDisponiblesTriesParTarifAsc() {
        return vehiculeService.getVehiculesDisponiblesTriesParTarifAsc();
    }

    // 18. Vehicules tries par tarif decroissant
    @GetMapping("/triesTarifDesc")
    public List<Vehicule> getVehiculesTriesParTarifDesc() {
        return vehiculeService.getVehiculesTriesParTarifDesc();
    }
}