package schpapps.genealogie.infrastructure.entrypoints.valueobject;

/**
 * Un lien enfant (individu) vers famille.
 * Permet de détecter les enfants adoptés (vs standard = birth) avec le tag PEDI.
 * Attention ce lien est ensuite porté au sein des familles (LienFiliation).
 *
 * @param idFamilleEnfant L'identifiant de la famille dont l'individu concerné est l'un des "enfants".
 * @param type Le type de filiation (par défaut : birth).
 */
public record LienFamilleEnfantParsed(String idFamilleEnfant, String type) {

    private static final String TYPE_DEFAULT = "birth";

    public LienFamilleEnfantParsed {
        type = type == null || type.isBlank() ? TYPE_DEFAULT : type;
    }
}
