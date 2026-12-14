package schpapps.genealogie.domain.valueobject;

/**
 * Les types d'événements individuels ou familiaux connus.
 */
public enum TypeEvenement {

    // Individu - Etat civil et cycle de vie
    NAISSANCE,
    DECES,
    INHUMATION,
    CREMATION,
    ADOPTION,
    TITRE,
    EDUCATION,
    FAIT,

    // Individu - Religion et sacrements
    BAPTEME_ENFANT,
    BAPTEME_ADULTE,
    BAPTEME,
    BAPTEME_MORMON,
    CONFIRMATION,
    PREMIERE_COMMUNION,
    BENEDICTION,
    ORDINATION,
    BAR_MITZVAH,
    BAT_MITZVAH,
    RELIGION,

    // Individu - Vie civil, juridique et migrations
    EMIGRATION,
    IMMIGRATION,
    NATURALISATION,
    DIPLOME,
    RETRAITE,
    HOMOLOGATION_TESTAMENT,
    TESTAMENT,
    PROFESSION,
    NIVEAU_ETUDES,
    NATIONALITE,

    // Famille - Union et fiancailles
    MARIAGE,
    FIANCAILLES,
    PUBLICATION_BANS,
    CONTRAT_MARIAGE,
    LICENCE_MARIAGE,
    DOT_MARIAGE,

    // Famille - Separation et fin d'union
    DIVORCE,
    DEMANDE_DIVORCE,
    ANNULATION_MARIAGE,

    // Partagé
    RECENSEMENT,
    RESIDENCE,
    EVENEMENT,

    // Autre
    AUTRE

}
