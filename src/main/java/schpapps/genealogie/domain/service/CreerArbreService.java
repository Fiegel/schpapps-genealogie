package schpapps.genealogie.domain.service;

import schpapps.genealogie.domain.entite.*;
import schpapps.genealogie.domain.ports.inbound.CreerArbreUseCase;
import schpapps.genealogie.domain.ports.inbound.commande.CreerArbreCommande;
import schpapps.genealogie.domain.ports.outbound.ArbreInitialisationRepository;
import schpapps.genealogie.domain.valueobject.LienFiliation;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static java.lang.System.Logger.Level.INFO;

/**
 * Le service de création de nouveaux arbres généalogiques.
 */
public class CreerArbreService implements CreerArbreUseCase {

    private static final System.Logger LOGGER = System.getLogger(CreerIndividuService.class.getName());

    private final ArbreInitialisationRepository arbreInitialisationRepository;

    /**
     * Constructeur valué.
     *
     * @param arbreInitialisationRepository Le repository (port) gérant l'initialisation des arbres généalogiques.
     */
    public CreerArbreService(final ArbreInitialisationRepository arbreInitialisationRepository) {
        this.arbreInitialisationRepository = arbreInitialisationRepository;
    }

    @Override
    public Arbre executer(final CreerArbreCommande commande) {
        final List<CreerArbreCommande.Individu> individuCommandeList = commande.individuList();
        final List<CreerArbreCommande.Famille> familleCommandeList = commande.familleList();
        final List<CreerArbreCommande.ObjetMedia> objetMediaCommandeList = commande.objetMediaList();

        final Arbre arbreToSave = Arbre.generer(commande.nom(), commande.nomFichierOrigine());

        final List<ObjetMedia> objetMediaToSaveList = objetMediaCommandeList.stream()
                .map(objetMediaCommande -> convertObjetMediaFromCommande(objetMediaCommande, arbreToSave.id))
                .toList();
        final Map<String, String> objetMediaIdByIdOrigineMap = objetMediaToSaveList.stream()
                .filter(objetMedia -> objetMedia.idOrigine != null)
                .collect(Collectors.toMap(objetMedia -> objetMedia.idOrigine, objetMedia -> objetMedia.id));

        final List<Individu> individuToSaveList = individuCommandeList.stream()
                .map(individuCommande -> convertIndividuFromCommande(individuCommande, arbreToSave.id, objetMediaIdByIdOrigineMap))
                .toList();
        final Map<String, String> individuIdByIdOrigineMap = individuToSaveList.stream()
                .filter(individu -> individu.idOrigine != null)
                .collect(Collectors.toMap(individu -> individu.idOrigine, individu -> individu.id));

        final List<Famille> familleToSaveList = familleCommandeList.stream()
                .map(familleCommande -> convertFamilleFromCommande(familleCommande, arbreToSave.id, individuIdByIdOrigineMap, objetMediaIdByIdOrigineMap))
                .toList();

        arbreInitialisationRepository.saveArbreComplet(arbreToSave, individuToSaveList, familleToSaveList, objetMediaToSaveList);
        LOGGER.log(INFO, "Arbre créé = {0}, avec {1} individus, {2} familles et {3} objets média",
                arbreToSave.id,
                individuToSaveList.size(),
                familleToSaveList.size(),
                objetMediaToSaveList.size());

        return arbreToSave;
    }

    private Individu convertIndividuFromCommande(final CreerArbreCommande.Individu individuCommande,
            final String idArbre,
            final Map<String, String> objetMediaIdByIdOrigineMap) {
        final List<Evenement> evenementList = individuCommande.evenementList().stream()
                .map(evenement -> Evenement.generer(evenement.type(),
                        evenement.valeur(),
                        evenement.date(),
                        evenement.lieu(),
                        evenement.note()))
                .toList();

        final List<String> idObjetMediaList = individuCommande.idObjetMediaList().stream()
                .map(objetMediaIdByIdOrigineMap::get)
                .toList();

        return Individu.generer(individuCommande.id(),
                idArbre,
                individuCommande.sexe(),
                individuCommande.nomList(),
                evenementList,
                idObjetMediaList,
                individuCommande.attributComplementaireMap());
    }

    /**
     * TODO Implémenter un contrôle : si l'un des identifiants source n'est pas dans la map = c'est un problème
     */
    private Famille convertFamilleFromCommande(final CreerArbreCommande.Famille familleCommande,
            final String idArbre,
            final Map<String, String> individuIdByIdOrigineMap,
            final Map<String, String> objetMediaIdByIdOrigineMap) {
        final String idParent1 = individuIdByIdOrigineMap.get(familleCommande.idParent1());
        final String idParent2 = individuIdByIdOrigineMap.get(familleCommande.idParent2());

        final List<LienFiliation> enfantList = familleCommande.enfantList().stream()
                .map(lienFiliationCommande -> {
                    final String idEnfant = individuIdByIdOrigineMap.get(lienFiliationCommande.idEnfant());
                    return new LienFiliation(idEnfant, lienFiliationCommande.type());
                }).toList();

        final List<Evenement> evenementList = familleCommande.evenementList().stream()
                .map(evenement -> Evenement.generer(evenement.type(),
                        evenement.valeur(),
                        evenement.date(),
                        evenement.lieu(),
                        evenement.note()))
                .toList();

        final List<String> idObjetMediaList = familleCommande.idObjetMediaList().stream()
                .map(objetMediaIdByIdOrigineMap::get)
                .toList();

        return Famille.generer(familleCommande.id(),
                idArbre,
                idParent1,
                idParent2,
                enfantList,
                evenementList,
                idObjetMediaList,
                familleCommande.attributComplementaireMap());
    }

    private ObjetMedia convertObjetMediaFromCommande(final CreerArbreCommande.ObjetMedia objetMediaCommande, final String idArbre) {
        return ObjetMedia.generer(objetMediaCommande.id(),
                idArbre,
                objetMediaCommande.titre(),
                objetMediaCommande.cheminFichier(),
                objetMediaCommande.format(),
                objetMediaCommande.attributComplementaireMap());
    }
}
