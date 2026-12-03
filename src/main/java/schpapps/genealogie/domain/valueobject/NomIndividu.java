package schpapps.genealogie.domain.valueobject;

import java.util.Objects;

/**
 * Représentation d'un nom d'un individu, avec toutes ses complexités.
 *
 * @param type Le type (marital, de naissance, etc.).
 * @param nomComplet Le nom complet d'origine (Marie de LA TOUR).
 * @param nomFamille Le nom (LA TOUR).
 * @param particule La particule nobiliaire (de).
 * @param prenom Le prénom (Marie).
 * @param surnom Le surnom (La rousse).
 * @param prefixe Le préfixe (Dr.).
 * @param suffixe Le suffixe.
 */
public record NomIndividu(
        TypeNom type,
        String nomComplet,
        String nomFamille,
        String particule,
        String prenom,
        String surnom,
        String prefixe,
        String suffixe
) {

    public NomIndividu {
        Objects.requireNonNull(nomComplet);
        type = type == null ? TypeNom.NAISSANCE : type;
    }

    /**
     * Retourne une version du nom normalisée pour effectuer un tri alphabétique.
     * Si une particule existe, elle est placée après le nom de famille.
     * Les prénoms sont placés à la fin.
     * Exemple : LA TOUR (de), Jean.
     *
     * @return la version du nom normalisée pour le tri.
     */
    public String nomPourTri() {
        if (nomFamille != null) {
            final String particuleParentheses = (particule == null || particule.isBlank()) ? "" : ("(" + particule + ")");
            final String prenomVirgule = prenom == null || prenom.isBlank() ? "" : (", " + prenom);

            return nomFamille + particuleParentheses + prenomVirgule;
        }

        return nomComplet;
    }

    /**
     * Donne une version compacte (prenom + particule + nom de famille ; ou le texte brut en leur absence).
     */
    public String libelleCourt() {
        if (prenom != null && nomFamille != null) {
            final String particuleEspace = (particule == null || particule.isBlank()) ? "" : (particule + " ");

            return prenom + " " + particuleEspace + nomFamille;
        }

        return nomComplet;
    }
}
