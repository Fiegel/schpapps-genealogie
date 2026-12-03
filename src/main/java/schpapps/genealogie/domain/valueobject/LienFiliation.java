package schpapps.genealogie.domain.valueobject;

/**
 * Entité représentant le lien de filiation entre un individu et un enfant.
 *
 * @param idEnfant L'identifiant technique de l'enfant.
 * @param type Le type de filiation.
 */
public record LienFiliation(String idEnfant, TypeFiliation type) {

}
