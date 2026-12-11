package schpapps.genealogie.domain.ports.outbound;

import schpapps.genealogie.domain.entite.Famille;

import java.util.Optional;

/**
 * Le port des familles.
 */
public interface FamilleRepository {

    /**
     * Enregistre une famille.
     *
     * @param famille La famille à enregistrer.
     */
    void save(final Famille famille);

    /**
     * Recherche une famille à partir de son identifiant technique.
     *
     * @param id L'identifiant technique de la famille recherchée.
     * @return La famille trouvée.
     */
    Optional<Famille> getById(final String id);

}
