package schpapps.genealogie.domain.entite;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Objects;
import java.util.UUID;

/**
 * L'agrégat représentant un arbre généalogique entier.
 */
public class Arbre {

    private static final String PREFIXE_ID = "arbr-";

    public final String id;

    public final String nom;

    public final String nomFichierOrigine;

    public final LocalDateTime dateCreation;

    /**
     * Constructeur valué.
     *
     * @param id L'identifiant technique de l'arbre.
     * @param nom Le nom donné.
     * @param nomFichierOrigine Le nom du fichier GedCom qui a servi de base.
     * @param dateCreation La date de création de l'arbre dans le système.
     */
    public Arbre(final String id,
            final String nom,
            final String nomFichierOrigine,
            final LocalDateTime dateCreation) {
        this.id = Objects.requireNonNull(id);
        this.nom = nom;
        this.nomFichierOrigine = nomFichierOrigine;
        this.dateCreation = Objects.requireNonNull(dateCreation);
    }

    /**
     * Génère un nouvel arbre généalogique (avec un identifiant unique commençant par arbr-).
     *
     * @param nom Le nom donné.
     * @param nomFichierOrigine Le nom du fichier GedCom qui a servi de base.
     * @return Le nouvel arbre correspondant.
     */
    public static Arbre generer(final String nom, final String nomFichierOrigine) {
        final String idGenere = PREFIXE_ID + UUID.randomUUID().toString();
        final LocalDateTime maintenant = LocalDateTime.now(ZoneOffset.UTC);

        return new Arbre(idGenere, nom, nomFichierOrigine, maintenant);
    }

    @Override
    public boolean equals(final Object o) {
        if (!(o instanceof final Arbre arbre)) return false;
        return Objects.equals(id, arbre.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Arbre {"
                + "id='" + id + '\''
                + ", nom='" + nom + '\''
                + ", nomFichierOrigine='" + nomFichierOrigine + '\''
                + ", dateCreation=" + dateCreation
                + '}';
    }
}
