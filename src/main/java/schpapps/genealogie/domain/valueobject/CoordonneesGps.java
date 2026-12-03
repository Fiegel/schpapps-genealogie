package schpapps.genealogie.domain.valueobject;

/**
 * Représentation d'un point géographique par ses coordonnées GPS.
 *
 * @param latitude La latitude.
 * @param longitude La longitude.
 */
public record CoordonneesGps(double latitude, double longitude) {

    /**
     * Parse des coordonnées sous forme de chaines de caractères, de type valeurs ou direction + valeurs (eng. N/E/S/W ou fr. N/E/S/O).
     *
     * @param latitudeStr La latitude en String.
     * @param longitudeStr La longitude en String.
     * @return Les coordonnées GPS en double.
     */
    public static CoordonneesGps fromStrings(final String latitudeStr, final String longitudeStr) {
        double latitude = parseCoordonnee(latitudeStr);
        double longitude = parseCoordonnee(longitudeStr);

        return new CoordonneesGps(latitude, longitude);
    }

    private static double parseCoordonnee(final String coordonnee) {
        if (coordonnee == null || coordonnee.isBlank()) {
            return 0.0;
        }

        final String cleanCoordonnee = coordonnee.toUpperCase();
        final char orientation = cleanCoordonnee.charAt(0);

        if (orientation == 'N' || orientation == 'E') {
            return Double.parseDouble(cleanCoordonnee.substring(1));
        } else if (orientation == 'S' || orientation == 'W' || orientation == 'O') {
            return -Double.parseDouble(cleanCoordonnee.substring(1));
        } else {
            return 0.0;
        }
    }
}
