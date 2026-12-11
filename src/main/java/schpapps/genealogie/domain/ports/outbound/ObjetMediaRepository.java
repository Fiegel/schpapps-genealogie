package schpapps.genealogie.domain.ports.outbound;

import schpapps.genealogie.domain.entite.ObjetMedia;

import java.util.Optional;

/**
 * Le port des objets média.
 */
public interface ObjetMediaRepository {

    /**
     * Enregistre un objet média.
     *
     * @param objetMedia L'objet média à enregistrer.
     */
    void save(final ObjetMedia objetMedia);

    /**
     * Recherche un objet média à partir de son identifiant technique.
     *
     * @param id L'identifiant technique de l'objet média recherché.
     * @return L'objet média trouvé.
     */
    Optional<ObjetMedia> getById(final String id);

}
