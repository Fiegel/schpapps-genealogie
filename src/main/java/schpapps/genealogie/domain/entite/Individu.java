package schpapps.genealogie.domain.entite;

import schpapps.genealogie.domain.valueobject.AttributComplementaire;
import schpapps.genealogie.domain.valueobject.NomIndividu;
import schpapps.genealogie.domain.valueobject.Sexe;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Un individu.
 */
public class Individu {

    private static final String PREFIXE_ID = "indi-";

    public final String id;

    public final String idOrigine;

    public final String idArbre;

    public final Sexe sexe;

    public final List<NomIndividu> nomList;

    public final List<Evenement> evenementList;

    public final List<String> idObjetMediaList;

    public final List<AttributComplementaire> attributComplementaireList;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique, commençant par indi-.
     * @param idOrigine L'identifiant original, si provient d'une source externe.
     * @param idArbre L'identifiant technique de l'arbre généalogique propriétaire.
     * @param sexe Le sexe.
     * @param nomList La liste des noms.
     * @param evenementList La liste des événements liés.
     * @param idObjetMediaList La liste des identifiants techniques des objets média liés.
     * @param attributComplementaireList La liste des attributs complémentaires.
     */
    public Individu(final String id,
            final String idOrigine,
            final String idArbre,
            final Sexe sexe,
            final List<NomIndividu> nomList,
            final List<Evenement> evenementList,
            final List<String> idObjetMediaList,
            final List<AttributComplementaire> attributComplementaireList) {
        this.id = Objects.requireNonNull(id);
        this.idOrigine = idOrigine;
        this.idArbre = Objects.requireNonNull(idArbre);
        this.sexe = sexe == null ? Sexe.INCONNU : sexe;
        this.nomList = nomList == null ? List.of() : List.copyOf(nomList);
        this.evenementList = evenementList == null ? List.of() : List.copyOf(evenementList);
        this.idObjetMediaList = idObjetMediaList == null ? List.of() : List.copyOf(idObjetMediaList);
        this.attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);
    }

    /**
     * Génère un nouvel individu (génère aussi son identifiant technique indi-).
     *
     * @param idOrigine L'identifiant original, si provient d'une source externe.
     * @param idArbre L'identifiant technique de l'arbre généalogique propriétaire.
     * @param sexe Le sexe.
     * @param nomList La liste des noms de l'individu.
     * @param evenementList La liste des événements liés.
     * @param idObjetMediaList La liste des identifiants technique des objets média liés.
     * @param attributComplementaireList La liste des attributs complémentaires.
     * @return L'individu correspondant.
     */
    public static Individu generer(final String idOrigine,
            final String idArbre,
            final Sexe sexe,
            final List<NomIndividu> nomList,
            final List<Evenement> evenementList,
            final List<String> idObjetMediaList,
            final List<AttributComplementaire> attributComplementaireList) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new Individu(idGenere,
                idOrigine,
                idArbre,
                sexe,
                nomList,
                evenementList,
                idObjetMediaList,
                attributComplementaireList);
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof final Individu individu)) return false;
        return Objects.equals(id, individu.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Individu {"
                + "id='" + id + '\''
                + ", idOrigine='" + idOrigine + '\''
                + ", idArbre='" + idArbre + '\''
                + ", sexe=" + sexe
                + ", nomList=" + nomList
                + ", evenementList=" + evenementList
                + ", idObjetMediaList=" + idObjetMediaList
                + ", attributComplementaireList=" + attributComplementaireList
                + '}';
    }
}
