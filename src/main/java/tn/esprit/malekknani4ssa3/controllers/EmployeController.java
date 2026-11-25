package tn.esprit.malekknani4ssa3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.malekknani4ssa3.entities.Employe;
import tn.esprit.malekknani4ssa3.services.interfaces.IEmployeService;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/employe")
public class EmployeController {

    IEmployeService employeService;

    @PostMapping("/ajouter")
    public Employe ajouterEmploye(@RequestBody Employe e) {
        return employeService.ajouterEmploye(e);
    }

    @PutMapping("/modifier")
    public Employe updateEmploye(@RequestBody Employe e) {
        return employeService.updateEmploye(e);
    }

    @DeleteMapping("/supprimer/{id}")
    public void deleteEmploye(@PathVariable Long id) {
        employeService.deleteEmploye(id);
    }

    @GetMapping("/get/{id}")
    public Employe getEmploye(@PathVariable Long id) {
        return employeService.getEmploye(id);
    }

    @GetMapping("/getAll")
    public List<Employe> getEmployes() {
        return employeService.getEmployes();
    }

    // TP : Désaffecter employé
    @PutMapping("/desaffecter/{idEmploye}")
    public Employe desaffecterEmploye(@PathVariable Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }

    // TP : Affecter employé à agence
    @PutMapping("/affecter/{idEmploye}/{idAgence}")
    public Employe affecterEmploye(
            @PathVariable Long idEmploye,
            @PathVariable Long idAgence) {

        return employeService.affecterEmploye(idEmploye, idAgence);
    }
}