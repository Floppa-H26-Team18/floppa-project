package ca.ulaval.glo2003.api;


import ca.ulaval.glo2003.api.dto.SaleResponseDto;
import ca.ulaval.glo2003.api.dto.SaleListResponseDto;
import ca.ulaval.glo2003.application.service.SaleService;
import ca.ulaval.glo2003.domain.model.Sale;
import ca.ulaval.glo2003.infrastructure.config.AppContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;

@Path("sellers")
public class SaleRessource {

    private final SaleService saleService;

    public SaleRessource() {
        this.saleService = AppContext.getInstance().saleService;
    }

    @GET
    @Path("{sellerId}/sales")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getSales(@PathParam("sellerId") String sellerId) {
        List<Sale> sales = saleService.getSalesBySellerId(sellerId);

        List<SaleResponseDto> saleDtos = sales.stream()
                .map(sale -> new SaleResponseDto(
                        sale.getProductId(),
                        sale.getPrice(),
                        sale.getDate()
                ))
                .collect(Collectors.toList());

        SaleListResponseDto response = new SaleListResponseDto(saleDtos);
        return Response.ok(response).build();
    }

    @POST
    @Path("{sellerId}/sales")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addSale(
            @PathParam("sellerId") String sellerId,
            SaleResponseDto request) {
        saleService.addSale(sellerId, request.productId(), request.price());
        return Response.ok().build();
    }
}