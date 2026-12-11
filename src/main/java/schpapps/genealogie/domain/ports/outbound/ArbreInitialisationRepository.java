package schpapps.genealogie.domain.ports.outbound;

import schpapps.genealogie.domain.entite.Arbre;
import schpapps.genealogie.domain.entite.Famille;
import schpapps.genealogie.domain.entite.Individu;
import schpapps.genealogie.domain.entite.ObjetMedia;

import java.util.List;

/**
 * Le port à utiliser pour initialiser un arbre généalogique complet.
 * Son utilisation garantit une transaction unique pour toutes les entités et laisse le choix à l'infra quant à leur ordre d'insertion.
 */
public interface ArbreInitialisationRepository {

    /**
     * Enregistre un nouvel arbre généalogique complet (avec ces entités liées).
     *
     * @param arbre L'arbre généalogique (entité de base).
     * @param individuList La liste des individus qui composent l'arbre.
     * @param familleList La liste des familles liées.
     * @param objetMediaList La liste des objets média liés.
     */
    void saveArbreComplet(final Arbre arbre,
            final List<Individu> individuList,
            final List<Famille> familleList,
            final List<ObjetMedia> objetMediaList);

}
