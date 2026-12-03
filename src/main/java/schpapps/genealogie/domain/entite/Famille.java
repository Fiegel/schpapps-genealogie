package schpapps.genealogie.domain.entite;

import schpapps.genealogie.domain.valueobject.LienFiliation;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Une famille.
 */
public class Famille {

    private static final String PREFIXE_ID = "fami-";

    public final String id;

    public final String idOrigine;

    public final String idArbre;

    public final String idParent1;

    public final String idParent2;

    public final List<LienFiliation> enfantList;

    public final List<Evenement> evenementList;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique, commençant par fami-.
     * @param idOrigine L'identifiant de la famille dans la source externe d'origine.
     * @param idArbre L'identifiant technique de l'arbre propriétaire.
     * @param idParent1 L'identifiant technique de l'individu "père" / 1er parent.
     * @param idParent2 L'identifiant technique de l'individu "mère" / 2e parent.
     * @param enfantList La liste des enfants liés.
     * @param evenementList La liste des événements liés.
     */
    public Famille(final String id,
            final String idOrigine,
            final String idArbre,
            final String idParent1,
            final String idParent2,
            final List<LienFiliation> enfantList,
            final List<Evenement> evenementList) {
        this.id = Objects.requireNonNull(id);
        this.idOrigine = idOrigine;
        this.idArbre = Objects.requireNonNull(idArbre);
        this.idParent1 = idParent1;
        this.idParent2 = idParent2;
        this.enfantList = enfantList == null ? List.of() : List.copyOf(enfantList);
        this.evenementList = evenementList == null ? List.of() : List.copyOf(evenementList);
    }

    /**
     * Crée une nouvelle famille avec les parents en point de départ.
     *
     * @param idOrigine L'identifiant de la famille dans la source externe d'origine.
     * @param idArbre L'identifiant technique de l'arbre propriétaire.
     * @param idParent1 L'identifiant technique du "père" / 1er parent.
     * @param idParent2 L'identifiant technique de la "mère" / 2e parent.
     * @return La nouvelle famille avec des listes d'enfants et d'événements vides.
     */
    public static Famille genererFromParents(final String idOrigine,
            final String idArbre,
            final String idParent1,
            final String idParent2) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new Famille(idGenere,
                idOrigine,
                idArbre,
                idParent1,
                idParent2,
                List.of(),
                List.of());
    }

    /**
     * Crée une nouvelle famille à partir d'une liste d'enfants.
     *
     * @param idOrigine L'identifiant de la famille dans la source externe d'origine.
     * @param idArbre L'identifiant technique de l'arbre propriétaire.
     * @param enfantList La liste des enfants liés à la famille.
     * @return La nouvelle famille sans parents, ni événements.
     */
    public static Famille genererFromEnfants(final String idOrigine,
            final String idArbre,
            final List<LienFiliation> enfantList) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new Famille(idGenere,
                idOrigine,
                idArbre,
                null,
                null,
                enfantList,
                List.of());
    }
}
