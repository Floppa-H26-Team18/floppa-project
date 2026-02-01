package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.exceptions.ExceptionParametreInvalide;
import ca.ulaval.glo2003.exceptions.ExceptionParametreManquant;
import ca.ulaval.glo2003.exceptions.ExceptionRessourceNonTrouvee;
import ca.ulaval.glo2003.dto.RequeteProduit;
import ca.ulaval.glo2003.dto.ReponseErreur;
import ca.ulaval.glo2003.service.ServiceProduit;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RessourceProduit {

    private final ServiceProduit serviceProduit;

    public RessourceProduit() {
        this.serviceProduit = new ServiceProduit();
    }

    /**
     * POST /products
     * Crée un nouveau produit
     *
     * @param sellerIdHeader L'ID du vendeur (depuis le header X-Seller-Id)
     * @param requete        Les données du produit (depuis le body JSON)
     * @return Response HTTP (201 CREATED ou erreur)
     */
    @POST
    public Response creerProduit(
            @HeaderParam("X-Seller-Id") String sellerIdHeader,
            RequeteProduit requete) {

        try {
            // Appeler le service pour créer le produit
            String produitId = serviceProduit.creerProduit(requete, sellerIdHeader);

            // Construire l'URI du produit créé
            String location = "http://localhost:8080/products/" + produitId;

            // Retourner 201 CREATED avec le header Location
            return Response
                    .status(Response.Status.CREATED)
                    .header("Location", location)
                    .build();

        } catch (ExceptionParametreManquant e) {
            // 400 BAD REQUEST : paramètre manquant
            ReponseErreur erreur = new ReponseErreur("MISSING_PARAMETER", e.getMessage());
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(erreur)
                    .build();

        } catch (ExceptionParametreInvalide e) {
            // 400 BAD REQUEST : paramètre invalide
            ReponseErreur erreur = new ReponseErreur("INVALID_PARAMETER", e.getMessage());
            return Response
                    .status(Response.Status.BAD_REQUEST)
                    .entity(erreur)
                    .build();

        } catch (ExceptionRessourceNonTrouvee e) {
            // 404 NOT FOUND : vendeur n'existe pas
            ReponseErreur erreur = new ReponseErreur("NOT_FOUND", e.getMessage());
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .entity(erreur)
                    .build();

        } catch (Exception e) {
            // 500 INTERNAL SERVER ERROR : erreur inattendue
            ReponseErreur erreur = new ReponseErreur("INTERNAL_ERROR", "Une erreur interne s'est produite");
            return Response
                    .status(Response.Status.INTERNAL_SERVER_ERROR)  // 500
                    .entity(erreur)
                    .build();
        }
    }
}