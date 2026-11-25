package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Contrat;
import java.util.List;

public interface IContratService {
    Contrat ajouterContrat(Contrat c);
    Contrat updateContrat(Contrat c);
    void deleteContrat(Long id);
    Contrat getContrat(Long id);
    List<Contrat> getContrats();


}