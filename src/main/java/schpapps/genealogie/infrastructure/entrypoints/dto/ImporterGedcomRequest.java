package schpapps.genealogie.infrastructure.entrypoints.dto;

import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

/**
 * La requête DTO de l'importation d'un fichier GedCom pour créer un nouvel arbre généalogique basé sur celui-ci.
 *
 * @param nomArbre Le nom à donner à l'arbre.
 * @param fichier Le fichier des données.
 */
@Schema(description = "Requête pour importer un fichier GedCom et créer un nouvel arbre généalogique à partir de celui-ci")
public record ImporterGedcomRequest(
        @RestForm("nomArbre")
        @Schema(description = "Nom de l'arbre à importer", examples = "Arbre_Fiegel_2026", required = true)
        String nomArbre,

        @RestForm("fichier")
        @Schema(description = "Fichier GedCom (version 5.5+)", required = true)
        FileUpload fichier) {
}
