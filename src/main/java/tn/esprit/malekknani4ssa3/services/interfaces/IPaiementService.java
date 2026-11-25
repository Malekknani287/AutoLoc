package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Paiement;
import java.util.List;

public interface IPaiementService {
    Paiement ajouterPaiement(Paiement p);
    Paiement updatePaiement(Paiement p);
    void deletePaiement(Long id);
    Paiement getPaiement(Long id);
    List<Paiement> getPaiements();
}