package ca.ulaval.glo2003.api;

import ca.ulaval.glo2003.domain.Vendeur;
import ca.ulaval.glo2003.dto.RequeteVendeur;
import ca.ulaval.glo2003.repository.VendeurRepository;
import validator.VendeurValidator;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("sellers")
public class VendeurResource {

    private final VendeurRepository vendeurRepository;
    private final VendeurValidator vendeurValidator;

    public VendeurResource() {
        this.vendeurRepository = new VendeurRepository();
        this.vendeurValidator = new VendeurValidator();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response creerVendeur(RequeteVendeur requete, @Context UriInfo uriInfo) {
        vendeurValidator.validerRequeteVendeur(requete);

        Vendeur vendeur = new Vendeur();
        vendeur.setName(requete.getName());
        vendeur.setBirthdate(requete.getBirthdate());
        vendeur.setEmail(requete.getEmail());
        vendeur.setPhoneNumber(requete.getPhoneNumber());
        vendeur.setBio(requete.getBio());
        vendeurRepository.sauvegarder(vendeur);

        URI location = uriInfo.getAbsolutePathBuilder()
                .path(vendeur.getId())
                .build();

        return Response.created(location).build();
    }
}