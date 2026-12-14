package schpapps.genealogie.infrastructure.entrypoints.valueobject;

import java.util.List;

/**
 * Un événement (emploi, marriage, etc.) lié à un individu ou à une famille dans un fichier GedCom.
 *
 * @param tag Le tag / type d'événement (BIRT, DEAT, OCCU...).
 * @param valeur La valeur (Boulanger...).
 * @param dateBrute La date, brute (15 MAY 1920, ABT 1850, etc.).
 * @param lieuBrut Le lieu brut (Lyon, 69000, France).
 * @param note Une note.
 * @param informationComplementaireList L'ensemble des autres attributs de l'entité.
 */
public record EvenementParsed(
        String tag,
        String valeur,
        String dateBrute,
        String lieuBrut,
        String note,
        List<InformationComplementaire> informationComplementaireList) {

    public EvenementParsed {
        informationComplementaireList = informationComplementaireList == null ? List.of() : List.copyOf(informationComplementaireList);
    }
}
