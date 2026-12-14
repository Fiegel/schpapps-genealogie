package schpapps.genealogie.domain.entite;

import schpapps.genealogie.domain.valueobject.AttributComplementaire;
import schpapps.genealogie.domain.valueobject.DateGenealogique;
import schpapps.genealogie.domain.valueobject.Lieu;
import schpapps.genealogie.domain.valueobject.TypeEvenement;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Entité qui représente un événement individuel ou familial
 * (au sens large : cela peut être aussi bien un mariage, qu'un accident de santé, qu'un nouveau travail...).
 */
public class Evenement {

    private static final String PREFIXE_ID = "even-";

    public final String id;

    public final TypeEvenement type;

    public final String valeur;

    public final DateGenealogique date;

    public final Lieu lieu;

    public final String note;

    public final List<AttributComplementaire> attributComplementaireList;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique, commençant par even-.
     * @param type Le type.
     * @param valeur La valeur.
     * @param date Les indications temporelles.
     * @param lieu Les informations du lieu.
     * @param note Une note.
     * @param attributComplementaireList Une liste d'attributs complémentaires.
     */
    public Evenement(final String id,
            final TypeEvenement type,
            final String valeur,
            final DateGenealogique date,
            final Lieu lieu,
            final String note,
            final List<AttributComplementaire> attributComplementaireList) {
        this.id = id;
        this.type = type;
        this.valeur = valeur;
        this.date = date;
        this.lieu = lieu;
        this.note = note;
        this.attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);
    }

    /**
     * Génère un nouvel événement (génère aussi son identifiant technique even-).
     *
     * @param type Le type.
     * @param valeur La valeur.
     * @param date Les indications temporelles.
     * @param lieu Les informations du lieu.
     * @param note Une note.
     * @param attributComplementaireList Une liste d'attributs complémentaires.
     * @return Le nouvel événement.
     */
    public static Evenement generer(final TypeEvenement type,
            final String valeur,
            final DateGenealogique date,
            final Lieu lieu,
            final String note,
            final List<AttributComplementaire> attributComplementaireList) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new Evenement(idGenere, type, valeur, date, lieu, note, attributComplementaireList);
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof final Evenement evenement)) return false;
        return Objects.equals(id, evenement.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Evenement {"
                + "id='" + id + '\''
                + ", type=" + type
                + ", valeur='" + valeur + '\''
                + ", date=" + date
                + ", lieu=" + lieu
                + ", note='" + note + '\''
                + ", attributComplementaireList=" + attributComplementaireList
                + '}';
    }
}
