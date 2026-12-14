package schpapps.genealogie.domain.entite;

import schpapps.genealogie.domain.valueobject.AttributComplementaire;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Un objet média.
 */
public class ObjetMedia {

    private static final String PREFIXE_ID = "obme-";

    public final String id;

    public final String idOrigine;

    public final String idArbre;

    public final String titre;

    public final String cheminFichier;

    public final String format;

    public final List<AttributComplementaire> attributComplementaireList;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique, commençant par obme-.
     * @param idOrigine L'identifiant de l'objet média dans la source externe d'origine.
     * @param idArbre L'identifiant technique de l'arbre généalogique propriétaire.
     * @param titre Le titre du média.
     * @param cheminFichier Le chemin du fichier.
     * @param format Le format.
     * @param attributComplementaireList La liste des attributs complémentaires.
     */
    public ObjetMedia(final String id,
            final String idOrigine,
            final String idArbre,
            final String titre,
            final String cheminFichier,
            final String format,
            final List<AttributComplementaire> attributComplementaireList) {
        this.id = Objects.requireNonNull(id);
        this.idOrigine = idOrigine;
        this.idArbre = Objects.requireNonNull(idArbre);
        this.titre = titre;
        this.cheminFichier = cheminFichier;
        this.format = format;
        this.attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);
    }

    /**
     * Crée un nouvel objet média à partir de ses informations et lui donne un nouvel identifiant technique.
     *
     * @param idOrigine L'identifiant de l'objet média dans la source externe d'origine.
     * @param idArbre L'identifiant technique de l'arbre généalogique propriétaire.
     * @param titre Le titre du média.
     * @param cheminFichier Le chemin du fichier.
     * @param format Le format.
     * @param attributComplementaireList La liste des attributs complémentaires.
     * @return Le nouvel objet média.
     */
    public static ObjetMedia generer(final String idOrigine,
            final String idArbre,
            final String titre,
            final String cheminFichier,
            final String format,
            final List<AttributComplementaire> attributComplementaireList) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID();

        return new ObjetMedia(idGenere,
                idOrigine,
                idArbre,
                titre,
                cheminFichier,
                format,
                attributComplementaireList);
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof final ObjetMedia that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "ObjetMedia{"
                + "id='" + id + '\''
                + ", idOrigine='" + idOrigine + '\''
                + ", idArbre='" + idArbre + '\''
                + ", titre='" + titre + '\''
                + ", cheminFichier='" + cheminFichier + '\''
                + ", format='" + format + '\''
                + ", attributComplementaireList=" + attributComplementaireList
                + '}';
    }
}
