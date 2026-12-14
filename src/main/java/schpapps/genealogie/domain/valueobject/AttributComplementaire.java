package schpapps.genealogie.domain.valueobject;

import java.util.List;
import java.util.Objects;

/**
 * Value object représentant un attribut complémentaire d'une famille, d'un individu, etc.
 * Un attribut complémentaire est une information qui ne possède actuellement aucune logique métier
 * (et ne sert qu'à 2 choses : être éventuellement présente à l'affichage complet de l'entité propriétaire et à ne perdre aucune information source).
 *
 * @param nom Le nom, le type, le tag.
 * @param valeur La valeur.
 * @param sousAttributList Les sous-informations.
 */
public record AttributComplementaire(
        String nom,
        String valeur,
        List<AttributComplementaire> sousAttributList) {

    public AttributComplementaire {
        Objects.requireNonNull(nom);
        sousAttributList = sousAttributList == null ? List.of() : List.copyOf(sousAttributList);
    }

    /**
     * Génère un nouvel attribut complémentaire sans enfant.
     *
     * @param nom Le nom, le type, le tag.
     * @param valeur La valeur.
     * @return Le nouvel attribut complémentaire sans sous-information.
     */
    public static AttributComplementaire simple(final String nom, final String valeur) {
        return new AttributComplementaire(nom, valeur, List.of());
    }
}
