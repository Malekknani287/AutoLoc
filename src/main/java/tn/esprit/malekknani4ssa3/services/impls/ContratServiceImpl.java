package tn.esprit.malekknani4ssa3.services.impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.malekknani4ssa3.entities.Contrat;
import tn.esprit.malekknani4ssa3.repositories.ContratRepository;
import tn.esprit.malekknani4ssa3.services.interfaces.IContratService;
import java.util.List;

@AllArgsConstructor
@Service
public class ContratServiceImpl implements IContratService {

    ContratRepository contratRepository;

    @Override
    public Contrat ajouterContrat(Contrat c) {
        return contratRepository.save(c);
    }

    @Override
    public Contrat updateContrat(Contrat c) {
        return contratRepository.save(c);
    }

    @Override
    public void deleteContrat(Long id) {
        contratRepository.deleteById(id);
    }

    @Override
    public Contrat getContrat(Long id) {
        return contratRepository.findById(id).get();
    }

    @Override
    public List<Contrat> getContrats() {
        return contratRepository.findAll();
    }
}