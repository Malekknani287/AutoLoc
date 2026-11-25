package tn.esprit.malekknani4ssa3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.malekknani4ssa3.entities.Vehicule;
import tn.esprit.malekknani4ssa3.services.interfaces.IVehiculeService;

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
}