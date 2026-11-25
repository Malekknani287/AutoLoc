package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Employe;
import java.util.List;

public interface IEmployeService {

    Employe ajouterEmploye(Employe e);

    Employe updateEmploye(Employe e);

    void deleteEmploye(Long id);

    Employe getEmploye(Long id);

    List<Employe> getEmployes();

    Employe desaffecterEmploye(Long idEmploye);

    Employe affecterEmploye(Long idEmploye, Long idAgence);
}