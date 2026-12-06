package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Contrat;

import java.math.BigDecimal;
import java.util.List;

public interface IContratService {
    public Contrat ajouterContrat(Contrat contrat);
    public Contrat modifierContrat(Contrat contrat);
    public Contrat getContratById(Long id);
    public List<Contrat> getAllContrat();
    public Contrat supprimerContratById(Long id);

    // Partie 3 : SQL natif
    public BigDecimal getTotalPaiementsContrat(Long idContrat);

    // Atelier JPQL
    public List<Contrat> getContratsParClient(Long idClient);
}
