package schpapps.genealogie.domain.ports.inbound.commande;

import schpapps.genealogie.domain.valueobject.*;

import java.util.List;

/**
 * La commande de création d'un arbre généalogique.
 *
 * @param nom Le nom.
 * @param nomFichierOrigine Le nom de fichier d'origine.
 * @param individuList La liste des individus liés.
 * @param familleList La liste des familles liées.
 * @param objetMediaList La liste des objets média liés aux individus et aux familles.
 */
public record CreerArbreCommande(
        String nom,
        String nomFichierOrigine,
        List<Individu> individuList,
        List<Famille> familleList,
        List<ObjetMedia> objetMediaList) {

    /**
     * Constructeur avec validation des données.
     */
    public CreerArbreCommande {
        individuList = individuList == null ? List.of() : List.copyOf(individuList);
        familleList = familleList == null ? List.of() : List.copyOf(familleList);
        objetMediaList = objetMediaList == null ? List.of() : List.copyOf(objetMediaList);

        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        }

        if (individuList.isEmpty()) {
            throw new IllegalArgumentException("Un arbre sans aucun individu ne peut pas exister.");
        }
    }

    /**
     * Un individu à créer au sein du nouvel arbre généalogique.
     *
     * @param id L'identifiant de l'individu dans la source externe d'origine.
     * @param sexe Le sexe de l'individu.
     * @param nomList La liste des noms, avec leurs informations.
     * @param evenementList La liste des événements liés.
     * @param idObjetMediaList La liste des identifiants des objets média liés.
     * @param attributComplementaireMap La map des attributs complémentaires liés.
     */
    public record Individu(
            String id,
            Sexe sexe,
            List<NomIndividu> nomList,
            List<Evenement> evenementList,
            List<String> idObjetMediaList,
            List<AttributComplementaire> attributComplementaireList) {

        /**
         * Constructeur avec validation des données.
         */
        public Individu {
            nomList = nomList == null ? List.of() : List.copyOf(nomList);
            evenementList = evenementList == null ? List.of() : List.copyOf(evenementList);
            idObjetMediaList = idObjetMediaList == null ? List.of() : List.copyOf(idObjetMediaList);
            attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);

            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("L'identifiant source ne peut pas être vide.");
            }

            if (sexe == null) {
                throw new IllegalArgumentException("Le sexe ne peut pas être null.");
            }
        }
    }

    /**
     * Une famille à créer au sein du nouvel arbre généalogique.
     *
     * @param id L'identifiant de la famille dans la source externe d'origine.
     * @param idParent1 L'identifiant du "père" / du parent n°1.
     * @param idParent2 L'identifiant de la "mère" / du parent n°2.
     * @param enfantList La liste des individus "enfants" liés.
     * @param evenementList La liste des événements liés.
     * @param idObjetMediaList La liste des identifiants des objets média liés.
     * @param attributComplementaireList La liste des attributs complémentaires liés.
     */
    public record Famille(
            String id,
            String idParent1,
            String idParent2,
            List<LienFiliation> enfantList,
            List<Evenement> evenementList,
            List<String> idObjetMediaList,
            List<AttributComplementaire> attributComplementaireList) {

        /**
         * Constructeur avec validation des données.
         */
        public Famille {
            enfantList = enfantList == null ? List.of() : List.copyOf(enfantList);
            evenementList = evenementList == null ? List.of() : List.copyOf(evenementList);
            idObjetMediaList = idObjetMediaList == null ? List.of() : List.copyOf(idObjetMediaList);
            attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);

            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("L'identifiant source ne peut pas être vide.");
            }

            if (idParent1 == null && idParent2 == null && enfantList.isEmpty()) {
                throw new IllegalArgumentException("La famille ne peut pas être totalement vide d'individus.");
            }
        }
    }

    /**
     * Un événement appartenant à une famille ou à un individu à créer au sein du nouvel arbre généalogique.
     *
     * @param type Le type d'événement.
     * @param valeur La valeur.
     * @param date La date au sens généalogique.
     * @param lieu Le lieu et ses informations.
     * @param note Une note complémentaire.
     */
    public record Evenement(
            TypeEvenement type,
            String valeur,
            DateGenealogique date,
            Lieu lieu,
            String note,
            List<AttributComplementaire> attributComplementaireList) {

        /**
         * Constructeur avec validation des données.
         */
        public Evenement {
            attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);

            if (type == null) {
                throw new IllegalArgumentException("Le type d'événement ne peut pas être null.");
            }

            if (valeur == null || valeur.isBlank()) {
                throw new IllegalArgumentException("La valeur ne peut pas être vide.");
            }
        }
    }

    /**
     * Un lien de filiation appartenant à une famille à créer au sein du nouvel arbre généalogique.
     *
     * @param idEnfant L'identifiant de l'individu "enfant" concerné.
     * @param type Le type de filiation.
     */
    public record LienFiliation(
            String idEnfant,
            TypeFiliation type) {

        /**
         * Constructeur avec validation des données.
         */
        public LienFiliation {
            if (idEnfant == null || idEnfant.isBlank()) {
                throw new IllegalArgumentException("L'identifiant de l'enfant ne peut pas être vide.");
            }

            if (type == null) {
                throw new IllegalArgumentException("Le type de filiation ne peut pas être null.");
            }
        }
    }

    /**
     * Un objet média à créer dans le nouvel arbre généalogique, lié à une famille ou un individu.
     *
     * @param id L'identifiant de l'objet média dans la source externe d'origine.
     * @param titre Le titre.
     * @param cheminFichier Le chemin du fichier dans la source externe d'origine.
     * @param format Le format.
     * @param attributComplementaireList La liste des attributs complémentaires liés.
     */
    public record ObjetMedia(
            String id,
            String titre,
            String cheminFichier,
            String format,
            List<AttributComplementaire> attributComplementaireList) {

        /**
         * Constructeur avec validation des données.
         */
        public ObjetMedia {
            attributComplementaireList = attributComplementaireList == null ? List.of() : List.copyOf(attributComplementaireList);

            if (id == null || id.isBlank()) {
                throw new IllegalArgumentException("L'identifiant source ne peut pas être vide.");
            }
        }
    }
}
