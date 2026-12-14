package schpapps.genealogie.infrastructure.entrypoints.valueobject;

/**
 * Un nom d'un individu, issu d'un fichier GedCom.
 *
 * @param type Le type de nom (NICK, MARN, etc.).
 * @param nomComplet Le nom complet.
 * @param nomFamille Le nom de famille.
 * @param particule La particule (de, van, etc.).
 * @param prenom Le prénom.
 * @param surnom Le surnom.
 * @param prefixe Le préfixe.
 * @param suffixe Le suffixe.
 */
public record NomIndividuParsed(
        String type,
        String nomComplet,
        String nomFamille,
        String particule,
        String prenom,
        String surnom,
        String prefixe,
        String suffixe) {
}
