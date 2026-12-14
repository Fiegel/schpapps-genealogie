package schpapps.genealogie.infrastructure.entrypoints;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import schpapps.genealogie.domain.entite.Arbre;
import schpapps.genealogie.domain.ports.inbound.CreerArbreUseCase;
import schpapps.genealogie.domain.ports.inbound.commande.CreerArbreCommande;
import schpapps.genealogie.infrastructure.entrypoints.adapter.GedcomParserAdapter;
import schpapps.genealogie.infrastructure.entrypoints.dto.ErrorResponse;
import schpapps.genealogie.infrastructure.entrypoints.dto.ImporterGedcomRequest;
import schpapps.genealogie.infrastructure.entrypoints.mapper.GedcomParsedToCommandeMapper;
import schpapps.genealogie.infrastructure.entrypoints.valueobject.GedcomParsed;
import schpapps.genealogie.infrastructure.entrypoints.valueobject.RapportDiagnostic;
import schpapps.genealogie.infrastructure.entrypoints.valueobject.SeveriteRapportDiagnostic;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

/**
 * Le controller pour l'importation de fichiers GEDCOM.
 */
@Path("/api/gedcom")
@Tag(name = "GEDCOM", description = "Importation et traitement de fichiers GEDCOM")
public class GedcomResource {

    private final GedcomParserAdapter gedcomParserAdapter;

    private final CreerArbreUseCase creerArbreUseCase;

    /**
     * Constructeur valué.
     *
     * @param gedcomParserAdapter Le parser de fichiers GedCom.
     * @param creerArbreUseCase Le scénario de création d'un nouvel arbre généalogique.
     */
    public GedcomResource(final GedcomParserAdapter gedcomParserAdapter,
            final CreerArbreUseCase creerArbreUseCase) {
        this.gedcomParserAdapter = gedcomParserAdapter;
        this.creerArbreUseCase = creerArbreUseCase;
    }

    /**
     * Importe un fichier GEDCOM et lance son parsing.
     *
     * @param request La requête contenant le fichier GEDCOM à importer.
     * @return La réponse indiquant le succès ou l'échec de l'importation.
     * @throws IOException En cas d'erreur de lecture du fichier.
     */
    @POST
    @Path("/import")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Importer un fichier GEDCOM et créer un nouvel arbre généalogique basé dessus",
            description = "Lecture d'un fichier .ged, lance son parsing, convertit le résultat en arbre généalogique et l'enregistre en base de données.")
    @APIResponses(value = {
            @APIResponse(responseCode = "200",
                    description = "Le fichier GEDCOM a été importé et traité avec succès."),
            @APIResponse(responseCode = "400",
                    description = "Fichier manquant, illisible ou données incorrectes.",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ErrorResponse.class))),
            @APIResponse(responseCode = "500",
                    description = "Erreur inattendue lors de l'importation.",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(implementation = ErrorResponse.class)))
    })
    public Response importerGedcom(final ImporterGedcomRequest request) throws IOException {
        if (request.fichier() == null || request.fichier().filePath() == null) {
            throw new IllegalArgumentException("Un fichier GEDCOM est requis.");
        }

        final String nomFichier = request.fichier().fileName();

        if (!nomFichier.toLowerCase().endsWith(".ged")) {
            throw new IllegalArgumentException("Format de fichier non supporté. Le fichier doit être un fichier .ged");
        }

        final String nomArbre = (request.nomArbre() == null || request.nomArbre().isBlank())
                ? nomFichier.replaceFirst("[.][^.]+$", "")
                : request.nomArbre().trim();

        try (var inputStream = Files.newInputStream(request.fichier().filePath())) {
            final GedcomParsed gedcomParsed = gedcomParserAdapter.parse(nomArbre, nomFichier, inputStream);

            final List<RapportDiagnostic> rapportList = gedcomParsed.rapportDiagnosticList();
            final boolean hasSevereDiagnostic = rapportList.stream().anyMatch(rapport -> rapport.severite() == SeveriteRapportDiagnostic.SEVERE);
            if (hasSevereDiagnostic) {
                // return 400 with diagnostic list
                return Response.status(Response.Status.BAD_REQUEST).entity(rapportList).build();
            }

            final CreerArbreCommande creerArbreCommande = GedcomParsedToCommandeMapper.toCommande(gedcomParsed);
            final Arbre arbre = creerArbreUseCase.executer(creerArbreCommande);

            return Response.status(Response.Status.CREATED).entity(gedcomParsed).build();
        }
    }
}
