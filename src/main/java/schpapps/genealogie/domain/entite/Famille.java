package schpapps.genealogie.domain.entite;

import schpapps.genealogie.domain.valueobject.AttributComplementaire;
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

    public final List<String> idObjetMediaList;

    public final List<AttributComplementaire> attributComplementaireList;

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
     * @param idObjetMediaList La liste des identifiants techniques des objets médias liés.
     * @param attributComplementaireList La liste des attributs complémentaires.
     */
    public Famille(final String id,
            final String idOrigine,
            final String idArbre,
            final String idParent1,
            final String idParent2,
            final List<LienFiliation> enfantList,
            final List<Evenement> evenementList,
            final List<String> idObjetMediaList,
            final List<AttributComplementaire> attributComplementaireList) {
        this.id = Objects.requireNonNull(id);
        this.idOrigine = idOrigine;
        this.idArbre = Objects.requireNonNull(idArbre);
        this.idParent1 = idParent1;
        this.idParent2 = idParent2;
        this.enfantList = enfantList == null ? List.of() : List.copyOf(enfantList);
        this.evenementList = evenementList == null ? List.of() : List.copyOf(evenementList);
        this.idObjetMediaList = idObjetMediaList == null ? List.of() : List.copyOf(idObjetMediaList);
        this.attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);
    }

    /**
     * Crée une nouvelle famille, avec un identifiant technique commençant par fami-.
     *
     * @param idOrigine L'identifiant de la famille dans la source externe d'origine.
     * @param idArbre L'identifiant technique de l'arbre propriétaire.
     * @param idParent1 L'identifiant technique du "père" / 1er parent.
     * @param idParent2 L'identifiant technique de la "mère" / 2e parent.
     * @param enfantList La liste des liens de filiation.
     * @param evenementList La liste des événements liés.
     * @param idObjetMediaList La liste des identifiants techniques des objets média liés.
     * @param attributComplementaireList La liste des attributs complémentaires.
     * @return La nouvelle famille.
     */
    public static Famille generer(final String idOrigine,
            final String idArbre,
            final String idParent1,
            final String idParent2,
            final List<LienFiliation> enfantList,
            final List<Evenement> evenementList,
            final List<String> idObjetMediaList,
            final List<AttributComplementaire> attributComplementaireList) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new Famille(idGenere,
                idOrigine,
                idArbre,
                idParent1,
                idParent2,
                enfantList,
                evenementList,
                idObjetMediaList,
                attributComplementaireList);
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof final Famille famille)) return false;
        return Objects.equals(id, famille.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Famille{"
                + "id='" + id + '\''
                + ", idOrigine='" + idOrigine + '\''
                + ", idArbre='" + idArbre + '\''
                + ", idParent1='" + idParent1 + '\''
                + ", idParent2='" + idParent2 + '\''
                + ", enfantList=" + enfantList
                + ", evenementList=" + evenementList
                + ", idObjetMediaList=" + idObjetMediaList
                + ", attributComplementaireList=" + attributComplementaireList
                + '}';
    }
}
