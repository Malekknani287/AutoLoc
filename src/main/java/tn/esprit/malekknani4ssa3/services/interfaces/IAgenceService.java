package tn.esprit.malekknani4ssa3.services.interfaces;

import tn.esprit.malekknani4ssa3.entities.Agence;

import java.util.List;

public interface IAgenceService {
    public Agence  ajouterAgence(Agence a);
    public Agence updateAgence(Agence a);
    public void deleteAgence(Long id);
    public Agence getAgence(Long id);
    public List<Agence> getAgences();

    // ===== Chap 11 : Keywords =====
    public List<Agence> getAgencesByVille(String ville);          // 4
    public List<Agence> getAgencesByNomFinissantPar(String nom);  // 7
}
