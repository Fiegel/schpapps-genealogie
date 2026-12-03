package schpapps.genealogie.domain.valueobject;

/**
 * Les différents types de calendriers reconnus.
 */
public enum CalendrierGenealogique {

    GREGORIEN,             // Le calendrier par défaut (depuis le 20 déc. 1582 en France)
    REPUBLICAIN,           // @#DFRENCH R@ : 1792 - 1805 en France
    JULIEN,                // @#DJULIAN@ : Avant déc. 1582 en France (ou jusqu'en 1752 en Angleterre, 1918 en Russie)
    HEBREU,                // @#DHEBREW@
    INCONNU

}
