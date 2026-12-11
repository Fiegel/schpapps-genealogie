package schpapps.genealogie.domain.ports.inbound;

import schpapps.genealogie.domain.entite.Arbre;
import schpapps.genealogie.domain.ports.inbound.commande.CreerArbreCommande;

/**
 * Scénario de la création d'un arbre généalogique entier.
 */
public interface CreerArbreUseCase {

    /**
     * Exécute la création d'un nouvel arbre généalogique.
     *
     * @param commande La commande contenant les données.
     * @return L'arbre généalogique créé.
     */
    Arbre executer(final CreerArbreCommande commande);

}
