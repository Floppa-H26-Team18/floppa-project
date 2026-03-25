package ca.ulaval.glo2003;

import ca.ulaval.glo2003.api.HealthResource;
import ca.ulaval.glo2003.api.offerRessource;
import ca.ulaval.glo2003.api.ProductResource;
import ca.ulaval.glo2003.api.SellerResource;
import ca.ulaval.glo2003.infrastructure.config.AppContext;
import java.net.URI;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

public class Main {
    public static final String BASE_URI = "http://0.0.0.0:8080/";

    public static void startServer(AppContext context) {
        final ResourceConfig rc =
                new ResourceConfig()
                        .register(new SellerResource(context.sellerService))
                        .register(new ProductResource(context.productService))
                        .register(new offerRessource(context.offerService))
                        .register(new HealthResource())
                        .packages("ca.ulaval.glo2003.api.exception.mapper");

        GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }

    public static void main(String[] args) {
        AppContext context = new AppContext();
        startServer(context);
        System.out.printf("Jersey app started with endpoints available at %s%n", BASE_URI);
    }
}