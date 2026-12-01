package tn.esprit.malekknani4ssa3.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.malekknani4ssa3.entities.Agence;

import java.util.List;


public interface AgenceRepository extends JpaRepository <Agence, Long> {

    // 4. Agences situees dans une ville donnee
    List<Agence> findByVille(String ville);

    // 7. Agences dont le nom se termine par une chaine
    List<Agence> findByNomEndingWith(String nom);
}
