package schpapps.genealogie.domain.valueobject;

import java.time.LocalDate;

/**
 * Représentation d'une date généalogique, quelque soit son calendrier et son type (exacte, période, etc.).
 *
 * @param texteBrut Le texte brut.
 * @param calendrier Le calendrier utilisé.
 * @param type Le type.
 * @param dateDebut La date de début (en cas de date EXACTE, ESTIMEE, APRES, PERIODE).
 * @param dateFin La date de fin (en cas de date EXACTE, ESTIMEE, AVANT, PERIODE).
 */
public record DateGenealogique(
        String texteBrut,
        CalendrierGenealogique calendrier,
        TypeDate type,
        LocalDate dateDebut,
        LocalDate dateFin) {

    /**
     * Génère une nouvelle date avec uniquement un texte brut.
     *
     * @param texteBrut Le texte de la date généalogique.
     * @return Une nouvelle date généalogique de type inconnue.
     */
    public static DateGenealogique genererBrute(final String texteBrut) {
        return new DateGenealogique(texteBrut, CalendrierGenealogique.GREGORIEN, TypeDate.INCONNUE, null, null);
    }

    /**
     * Retourne la date la plus pertinente pour ordonner chronologiquement les événements.
     * Exemple : pour un type AVANT, on retourne la date de fin (seule date renseignée) ; pour une PERIODE, on retoure la date de début.
     *
     * @return La date à utiliser pour trier.
     */
    public LocalDate datePourTri() {
        return dateDebut == null ? dateFin : dateDebut;
    }
}
