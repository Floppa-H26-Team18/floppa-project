package ca.ulaval.glo2003;

import java.net.URI;

import io.sentry.Sentry;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;

import ca.ulaval.glo2003.infrastructure.config.AppContext;

public class Main {
    public static final String BASE_URI = "http://0.0.0.0:8080/";

    public static void startServer() {
        final ResourceConfig rc = new ResourceConfig().packages("ca.ulaval.glo2003.api");
        GrizzlyHttpServerFactory.createHttpServer(URI.create(BASE_URI), rc);
    }

    public static void main(String[] args) {
        initSentry();
        AppContext.initialize();
        startServer();
        System.out.printf("Jersey app started with endpoints available at %s%n", BASE_URI);
    }

    private static void initSentry() {
        String dsn = System.getenv("SENTRY_DSN");
        if (dsn != null && !dsn.isBlank()) {
            Sentry.init(options -> {
                options.setDsn(dsn);
                options.setTracesSampleRate(1.0);
            });
            System.out.println("Sentry initialisé");
        } else {
            System.out.println("SENTRY_DSN non défini: Sentry désactivé");
        }
    }
}