
package tn.esprit.malekknani4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.malekknani4ssa3.entities.Agence;
import tn.esprit.malekknani4ssa3.repositories.AgenceRepository;
import tn.esprit.malekknani4ssa3.services.interfaces.IAgenceService;

import java.util.List;

@AllArgsConstructor
@Service
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence a) {
        return agenceRepository.save(a);
    }

    @Override
    public Agence updateAgence(Agence a) {
        return agenceRepository.save(a);
    }

    @Override
    public void deleteAgence(Long id) {
        agenceRepository.deleteById(id);
    }

    @Override
    public Agence getAgence(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Agence introuvable : " + id));
    }

    @Override
    public List<Agence> getAgences() {
        return agenceRepository.findAll();
    }

    // ===== Chap 11 : Keywords =====

    // 4
    @Override
    public List<Agence> getAgencesByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    // 7
    @Override
    public List<Agence> getAgencesByNomFinissantPar(String nom) {
        return agenceRepository.findByNomEndingWith(nom);
    }
}
