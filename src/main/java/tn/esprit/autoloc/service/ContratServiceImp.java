package tn.esprit.autoloc.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.ContratRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class ContratServiceImp implements IContratService {

    private final ContratRepository contratRepository;

    @Override
    public Contrat ajouterContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat modifierContrat(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    @Override
    public Contrat getContratById(Long id) {
        return contratRepository.findById(id).orElse(null);
    }

    @Override
    public List<Contrat> getAllContrat() {
        return contratRepository.findAll();
    }

    @Override
    public Contrat supprimerContratById(Long id) {
        Contrat contrat = getContratById(id);
        if (contrat != null) {
            contratRepository.deleteById(id);
        }
        return contrat;
    }

    // ===================== Partie 3 : SQL natif (nativeQuery = true) =====================

    @Override
    public BigDecimal getTotalPaiementsContrat(Long idContrat) {
        return contratRepository.calculerTotalPaiementsContrat(idContrat);
    }

    // ===================== Atelier JPQL =====================

    @Override
    public List<Contrat> getContratsParClient(Long idClient) {
        return contratRepository.findContratsParClient(idClient);
    }
}
