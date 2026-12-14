package schpapps.genealogie.infrastructure.entrypoints.mapper;

import schpapps.genealogie.domain.ports.inbound.commande.CreerArbreCommande;
import schpapps.genealogie.domain.valueobject.*;
import schpapps.genealogie.infrastructure.entrypoints.valueobject.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Mapper de {@link GedcomParsed} vers {@link CreerArbreCommande}.
 */
public final class GedcomParsedToCommandeMapper {

    private static final TypeFiliation DEFAUT_TYPE_FILIATION = TypeFiliation.BIOLOGIQUE;

    private GedcomParsedToCommandeMapper() {
    }

    public static CreerArbreCommande toCommande(final GedcomParsed gedcomParsed) {

        final List<CreerArbreCommande.Individu> individuList = new ArrayList<>(gedcomParsed.individuList().size());
        final Map<String, Map<String, TypeFiliation>> filiationMapByIdFamilleMap = new HashMap<>();

        for (final IndividuParsed individuParsed : gedcomParsed.individuList()) {
            final CreerArbreCommande.Individu individuCommande = toIndividuCommande(individuParsed);
            individuList.add(individuCommande);

            for (final LienFamilleEnfantParsed lienFamilleEnfantParsed : individuParsed.idFamilleEnfantList()) {
                final TypeFiliation typeFiliation = toTypeFiliation(lienFamilleEnfantParsed.type());
                final CreerArbreCommande.LienFiliation lienFiliationCommande = new CreerArbreCommande.LienFiliation(individuParsed.id(), typeFiliation);
                filiationMapByIdFamilleMap.computeIfAbsent(lienFamilleEnfantParsed.idFamilleEnfant(), k -> new HashMap<>()).put(individuParsed.id(), typeFiliation);
            }
        }

        final List<CreerArbreCommande.Famille> familleList = new ArrayList<>(gedcomParsed.familleList().size());
        for (final FamilleParsed familleParsed : gedcomParsed.familleList()) {
            final CreerArbreCommande.Famille familleCommande = toFamilleCommande(familleParsed, filiationMapByIdFamilleMap);
            familleList.add(familleCommande);
        }

        final List<CreerArbreCommande.ObjetMedia> objetMediaList = new ArrayList<>(gedcomParsed.objetMediaList().size());
        for (final ObjetMediaParsed objetMediaParsed : gedcomParsed.objetMediaList()) {
            final CreerArbreCommande.ObjetMedia objetMediaCommande = toObjetMediaCommande(objetMediaParsed);
            objetMediaList.add(objetMediaCommande);
        }

        return new CreerArbreCommande(gedcomParsed.nomArbre(),
                gedcomParsed.nomFichier(),
                individuList,
                familleList,
                objetMediaList);
    }

    private static CreerArbreCommande.Individu toIndividuCommande(final IndividuParsed individuParsed) {
        final Sexe sexe = toSexe(individuParsed.sexe());

        final List<NomIndividu> nomList = new ArrayList<>(individuParsed.nomList().size());
        for (final NomIndividuParsed nomParsed : individuParsed.nomList()) {
            final NomIndividu nomIndividu = toNomInvididu(nomParsed);
            nomList.add(nomIndividu);
        }

        final List<CreerArbreCommande.Evenement> evenementList = new ArrayList<>(individuParsed.evenementList().size());
        for (final EvenementParsed evenementParsed : individuParsed.evenementList()) {
            final CreerArbreCommande.Evenement evenementCommande = toEvenementCommande(evenementParsed);
            evenementList.add(evenementCommande);
        }

        final List<AttributComplementaire> attributComplementaireList = new ArrayList<>(individuParsed.informationComplementaireList().size());
        for (final InformationComplementaire informationComplementaire : individuParsed.informationComplementaireList()) {
            final AttributComplementaire attributComplementaire = toAttributComplementaire(informationComplementaire);
            attributComplementaireList.add(attributComplementaire);
        }

        return new CreerArbreCommande.Individu(individuParsed.id(),
                sexe,
                nomList,
                evenementList,
                individuParsed.idObjetMediaList(),
                attributComplementaireList);
    }

    /**
     * Convertit une famille lue d'un fichier GedCom en commande de création pour le domaine.
     * Note : utilise les liens enfants depuis les individus comme base, mais ce sont les listes de CHIL dans les familles qui font foi.
     * Les liens manquants sont créés par defaut en utilisant le type de filiation "BIOLOGIQUE".
     *
     * @param familleParsed La famille issue du fichier source.
     * @param filiationMapByIdFamilleMap La collection des liens enfants -> familles, avec les types de filiation associés.
     * @return La commande de création de famille.
     */
    private static CreerArbreCommande.Famille toFamilleCommande(final FamilleParsed familleParsed, final Map<String, Map<String, TypeFiliation>> filiationMapByIdFamilleMap) {

        final List<CreerArbreCommande.LienFiliation> enfantList = new ArrayList<>(familleParsed.idIndividuEnfantList().size());
        final Map<String, TypeFiliation> lienFiliationMap = filiationMapByIdFamilleMap.get(familleParsed.id());

        for (final String idEnfant : familleParsed.idIndividuEnfantList()) {
            final TypeFiliation typeFiliation = lienFiliationMap.getOrDefault(idEnfant, DEFAUT_TYPE_FILIATION);
            final CreerArbreCommande.LienFiliation lienFiliationCommande = new CreerArbreCommande.LienFiliation(idEnfant, typeFiliation);
            enfantList.add(lienFiliationCommande);
        }

        final List<CreerArbreCommande.Evenement> evenementList = new ArrayList<>(familleParsed.evenementList().size());
        for (final EvenementParsed evenementParsed : familleParsed.evenementList()) {
            final CreerArbreCommande.Evenement evenementCommande = toEvenementCommande(evenementParsed);
            evenementList.add(evenementCommande);
        }

        final List<AttributComplementaire> attributComplementaireList = new ArrayList<>(familleParsed.informationComplementaireList().size());
        for (final InformationComplementaire informationComplementaire : familleParsed.informationComplementaireList()) {
            final AttributComplementaire attributComplementaire = toAttributComplementaire(informationComplementaire);
            attributComplementaireList.add(attributComplementaire);
        }

        return new CreerArbreCommande.Famille(familleParsed.id(),
                familleParsed.idIndividuParent1(),
                familleParsed.idIndividuParent2(),
                enfantList,
                evenementList,
                familleParsed.idObjetMediaList(),
                attributComplementaireList);
    }

    private static CreerArbreCommande.ObjetMedia toObjetMediaCommande(final ObjetMediaParsed objetMediaParsed) {

        final List<AttributComplementaire> attributComplementaireList = new ArrayList<>(objetMediaParsed.informationComplementaireList().size());
        for (final InformationComplementaire informationComplementaire : objetMediaParsed.informationComplementaireList()) {
            final AttributComplementaire attributComplementaire = toAttributComplementaire(informationComplementaire);
            attributComplementaireList.add(attributComplementaire);
        }

        return new CreerArbreCommande.ObjetMedia(objetMediaParsed.id(),
                objetMediaParsed.titre(),
                objetMediaParsed.cheminFichier(),
                objetMediaParsed.format(),
                attributComplementaireList);
    }

    private static CreerArbreCommande.Evenement toEvenementCommande(final EvenementParsed evenementParsed) {
        final TypeEvenement typeEvenement = toTypeEvenement(evenementParsed.tag());

        final List<AttributComplementaire> attributComplementaireList = new ArrayList<>(evenementParsed.informationComplementaireList().size());
        for (final InformationComplementaire informationComplementaire : evenementParsed.informationComplementaireList()) {
            final AttributComplementaire attributComplementaire = toAttributComplementaire(informationComplementaire);
            attributComplementaireList.add(attributComplementaire);
        }

        return new CreerArbreCommande.Evenement(typeEvenement,
                dateEvenement,
                lieuEvenement,
                evenementParsed.note(),
                attributComplementaireList);
    }

    private static NomIndividu toNomInvididu(final NomIndividuParsed nomIndividuParsed) {
        final TypeNom typeNom = toTypeNom(nomIndividuParsed.type());

        return new NomIndividu(typeNom,
                nomIndividuParsed.nomComplet(),
                nomIndividuParsed.nomFamille(),
                nomIndividuParsed.particule(),
                nomIndividuParsed.prenom(),
                nomIndividuParsed.surnom(),
                nomIndividuParsed.prefixe(),
                nomIndividuParsed.suffixe());
    }

    private static AttributComplementaire toAttributComplementaire(final InformationComplementaire informationComplementaire) {

        if (informationComplementaire.sousInformationList() == null || informationComplementaire.sousInformationList().isEmpty()) {
            return AttributComplementaire.simple(informationComplementaire.tag(), informationComplementaire.valeur());
        }

        final List<AttributComplementaire> sousAttributList = new ArrayList<>(informationComplementaire.sousInformationList().size());
        for (final InformationComplementaire sousInformation : informationComplementaire.sousInformationList()) {
            final AttributComplementaire sousAttribut = toAttributComplementaire(sousInformation);
            sousAttributList.add(sousAttribut);
        }

        return new AttributComplementaire(informationComplementaire.tag(), informationComplementaire.valeur(), sousAttributList);
    }

    private static Sexe toSexe(final String sexe) {
        return switch (sexe) {
            case "M" -> Sexe.HOMME;
            case "F" -> Sexe.FEMME;
            case "X" -> Sexe.INTERSEXE;
            case null, default -> Sexe.INCONNU;
        };
    }

    private static TypeFiliation toTypeFiliation(final String type) {
        final String typeUpper = type == null ? null : type.toUpperCase();

        return switch (typeUpper) {
            case "BIRTH" -> TypeFiliation.BIOLOGIQUE;
            case "ADOPTED" -> TypeFiliation.ADOPTION;
            case "FOSTER" -> TypeFiliation.TUTELLE;
            case "SEALING" -> TypeFiliation.SCELLEMENT;
            case null, default -> TypeFiliation.INCONNU;
        };
    }

    private static TypeNom toTypeNom(final String type) {
        final String typeUpper = type == null ? null : type.toUpperCase();

        return switch (typeUpper) {
            case "AKA" -> TypeNom.ALIAS;
            case "MAIDEN" -> TypeNom.JEUNE_FILLE;
            case "MARRIED" -> TypeNom.MARITAL;
            case "PROFESSIONAL" -> TypeNom.PROFESSIONNEL;
            case "IMMIGRATION" -> TypeNom.IMMIGRATION;
            case null, default -> TypeNom.NAISSANCE; // "BIRTH" inclus
        };
    }
}
