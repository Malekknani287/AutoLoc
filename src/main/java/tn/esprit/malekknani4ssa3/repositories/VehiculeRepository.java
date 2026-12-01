package tn.esprit.malekknani4ssa3.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.malekknani4ssa3.entities.Agence;
import tn.esprit.malekknani4ssa3.entities.Vehicule;
import tn.esprit.malekknani4ssa3.entities.CategorieVehicule;
import tn.esprit.malekknani4ssa3.entities.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;


public interface VehiculeRepository extends JpaRepository <Vehicule, Long> {

    // ===== Partie I : Recherches simples =====
    // 1. Vehicules ayant une marque precise
    List<Vehicule> findByMarque(String marque);

    // 2. Vehicules d'une categorie donnee
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // 3. Vehicules ayant un statut donne (DISPONIBLE)
    List<Vehicule> findByStatut(StatutVehicule statut);

    // ===== Partie II : Recherches partielles =====
    // 5. Vehicules dont la marque contient une chaine
    List<Vehicule> findByMarqueContaining(String marque);

    // 6. Vehicules dont le modele commence par une chaine
    List<Vehicule> findByModeleStartingWith(String modele);

    // ===== Partie III : Comparaisons numeriques =====
    // 8. Tarif superieur a une valeur (100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // 9. Tarif inferieur a une valeur (50 DT)
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);

    // 10. Tarif superieur ou egal a une valeur (80 DT)
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ===== Partie IV : Combinaison de criteres =====
    // 11. Marque donnee ET statut DISPONIBLE
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // 12. Categorie SUV OU BERLINE
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule categorie1, CategorieVehicule categorie2);

    // 13. Marque donnee ET tarif inferieur a une valeur (100 DT)
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ===== Partie VI : Tri des resultats =====
    // 17. Vehicules disponibles tries par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    // 18. Vehicules tries par tarif decroissant
    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}
