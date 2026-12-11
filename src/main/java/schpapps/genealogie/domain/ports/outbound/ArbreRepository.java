package schpapps.genealogie.domain.ports.outbound;

import schpapps.genealogie.domain.entite.Arbre;

import java.util.Optional;

/**
 * Le port des arbres généalogiques.
 */
public interface ArbreRepository {

    /**
     * Enregistre un arbre.
     *
     * @param arbre L'arbre à enregistrer.
     */
    void save(final Arbre arbre);

    /**
     * Recherche un arbre à partir de son identifiant technique.
     *
     * @param id L'identifiant technique de l'arbre recherché.
     * @return L'arbre trouvé.
     */
    Optional<Arbre> getById(final String id);

}
