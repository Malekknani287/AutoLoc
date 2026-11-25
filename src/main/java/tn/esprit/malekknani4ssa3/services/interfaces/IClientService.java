package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Client;
import java.util.List;

public interface IClientService {
    Client ajouterClient(Client c);
    Client updateClient(Client c);
    void deleteClient(Long id);
    Client getClient(Long id);
    List<Client> getClients();
}