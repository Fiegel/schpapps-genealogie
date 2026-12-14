package schpapps.genealogie.domain.valueobject;

/**
 * Les différents types de noms qu'un individu peut posséder.
 */
public enum TypeNom {

    NAISSANCE,      // par défaut
    MARITAL,        // après union
    ALIAS,          // nom d'usage
    JEUNE_FILLE,    // nom de jeune fille AVANT union
    PROFESSIONNEL,  // nom professionnel (de scène, de plume, religieux, etc.)
    IMMIGRATION,    // nom pris lors d'un changement de pays
    AUTRE           // autres cas (nom modifié après adoption, par exemple)

}
