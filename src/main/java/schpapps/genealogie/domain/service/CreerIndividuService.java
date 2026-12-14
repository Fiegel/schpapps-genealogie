package schpapps.genealogie.domain.service;

import schpapps.genealogie.domain.entite.Evenement;
import schpapps.genealogie.domain.entite.Individu;
import schpapps.genealogie.domain.ports.inbound.CreerIndividuUseCase;
import schpapps.genealogie.domain.ports.inbound.commande.CreerIndividuCommande;
import schpapps.genealogie.domain.ports.outbound.IndividuRepository;
import schpapps.genealogie.domain.valueobject.*;

import java.util.List;
import java.util.Map;

import static java.lang.System.Logger.Level.INFO;

/**
 * Le service de création des individus.
 */
public class CreerIndividuService implements CreerIndividuUseCase {

    private static final System.Logger LOGGER = System.getLogger(CreerIndividuService.class.getName());

    private final IndividuRepository individuRepository;

    /**
     * Constructeur valué.
     *
     * @param individuRepository Le repository (port) des individus.
     */
    public CreerIndividuService(final IndividuRepository individuRepository) {
        this.individuRepository = individuRepository;
    }

    @Override
    public Individu executer(final CreerIndividuCommande commande) {
        final NomIndividu nomIndividu = new NomIndividu(TypeNom.NAISSANCE,
                commande.prenom() + " " + commande.nom(),
                commande.nom(),
                null,
                commande.prenom(),
                null,
                null,
                null);

        final Evenement evenement = Evenement.generer(TypeEvenement.NAISSANCE,
                null,
                new DateGenealogique(commande.dateNaissance().toString(),
                        CalendrierGenealogique.GREGORIEN,
                        TypeDate.EXACTE,
                        commande.dateNaissance(),
                        null),
                null,
                null);

        final Individu individuToSave = Individu.generer(null,
                "test",
                Sexe.getByName(commande.sexe()),
                List.of(nomIndividu),
                List.of(evenement),
                List.of(),
                Map.of());

        individuRepository.save(individuToSave);

        LOGGER.log(INFO, "Individu créé = {0}", individuToSave.id);

        return individuToSave;
    }
}
