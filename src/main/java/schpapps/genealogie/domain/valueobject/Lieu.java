package schpapps.genealogie.domain.valueobject;

import java.util.Objects;
import java.util.Set;

/**
 * Représentation d'un lieu.
 *
 * @param texteBrut Le texte original, utile en cas de parsing impossible.
 * @param lieuDit Le lieu-dit.
 * @param ville La ville.
 * @param codePostal Le code postal.
 * @param departement Le département.
 * @param region La région.
 * @param pays Le pays.
 * @param coordonneesGps Les coordonnées GPS.
 */
public record Lieu(
        String texteBrut,
        String lieuDit,
        String ville,
        String codePostal,
        String departement,
        String region,
        String pays,
        CoordonneesGps coordonneesGps) {

    private static final Set<String> LIBELLE_LIEU_DIT_SET = Set.of("lieu-dit", "lieudit", "paroisse", "parish", "hamlet", "subdivision");
    private static final Set<String> LIBELLE_VILLE_SET = Set.of("ville", "commune", "city", "town", "locality", "localité", "localite");
    private static final Set<String> LIBELLE_CODE_POSTAL_SET = Set.of("code", "postal", "zip", "insee");
    private static final Set<String> LIBELLE_DEPARTEMENT_SET = Set.of("département", "departement", "county", "district");
    private static final Set<String> LIBELLE_REGION_SET = Set.of("région", "region", "state", "province");
    private static final Set<String> LIBELLE_PAYS_SET = Set.of("pays", "country", "nation");

    public Lieu {
        Objects.requireNonNull(texteBrut);
    }

    /**
     * Génère un lieu à partir d'un texte brut.
     * Si ce texte est découpable selon un format donné (ex : "Lyon, 69000, Rhône, France" pour un format "Ville, Code Postal, Département, Pays"),
     * le texte est découpé et les différents attributs du lieu sont renseignés.
     * Adjoint aussi des coordonnées, si non nulles.
     *
     * @param texteBrut Le texte brut.
     * @param format Un format de découpage du texte brut.
     * @param coordonneesGps Les coordonnées GPS.
     * @return Le lieu généré.
     */
    public static Lieu genererAvecFormat(final String texteBrut, final String format, final CoordonneesGps coordonneesGps) {
        if (texteBrut == null || texteBrut.isBlank()) {
            return null;
        }

        // Si aucun format n'est spécifié, on ne conserve que le texte brut.
        if (format == null || format.isBlank()) {
            return new Lieu(texteBrut, null, null, null, null, null, null, coordonneesGps);
        }

        final String[] colonnesFormat = format.split(",", -1);
        final String[] valeursLieu = texteBrut.split(",", -1);

        String lieuDit = null;
        String ville = null;
        String codePostal = null;
        String departement = null;
        String region = null;
        String pays = null;

        final int nbElementsAComparer = Math.min(colonnesFormat.length, valeursLieu.length);

        for (int i = 0; i < nbElementsAComparer; i++) {
            final String valeur = valeursLieu[i].trim();

            if (valeur.isBlank()) {
                continue;
            }

            final String colonne = colonnesFormat[i].trim().toLowerCase();

            if (LIBELLE_LIEU_DIT_SET.contains(colonne)) {
                lieuDit = valeur;
            } else if (LIBELLE_VILLE_SET.contains(colonne)) {
                ville = valeur;
            } else if (LIBELLE_CODE_POSTAL_SET.contains(colonne)) {
                codePostal = valeur;
            } else if (LIBELLE_DEPARTEMENT_SET.contains(colonne)) {
                departement = valeur;
            } else if (LIBELLE_REGION_SET.contains(colonne)) {
                region = valeur;
            } else if (LIBELLE_PAYS_SET.contains(colonne)) {
                pays = valeur;
            }
        }

        return new Lieu(texteBrut, lieuDit, ville, codePostal, departement, region, pays, coordonneesGps);
    }

    /**
     * Donne une version compacte (ville + département ou pays ; ou le texte brut en leur absence).
     */
    public String libelleCourt() {
        if (ville != null && departement != null) {
            return ville + " (" + departement + ")";
        }

        if (ville != null && pays != null) {
            return ville + ", " + pays;
        }

        if (ville != null) {
            return ville;
        }

        return texteBrut;
    }
}
