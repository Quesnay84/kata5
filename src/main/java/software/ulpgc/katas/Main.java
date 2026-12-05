package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import software.ulpgc.katas.domain.InvalidRequestException;
import software.ulpgc.katas.infrastructure.Replica;
import software.ulpgc.katas.infrastructure.adapters.ConsulRegistry;
import software.ulpgc.katas.infrastructure.adapters.ContextInput;
import software.ulpgc.katas.infrastructure.adapters.GsonSeriesSerializer;
import software.ulpgc.katas.ports.Output;
import software.ulpgc.katas.usecases.CalculatePrimeSeriesUseCase;

import java.net.InetAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws Exception {
        Replica replica = new Replica(System.getenv("NODE_ID"), System.getenv("SERVICE_NAME"), InetAddress.getLocalHost().getHostAddress(), Integer.parseInt(System.getenv("PORT")));
        Javalin.create(Main::init).start(replica.port());
        new ConsulRegistry(HttpClient.newHttpClient(), URI.create(System.getenv("CONSUL_URL"))).register(replica);
    }

    private static void init(JavalinConfig config) {
        config.routes.before(context -> context.header("X-Node", System.getenv("NODE_ID")));
        config.routes.get("/primes", Main::primes);
        config.routes.get("/health", context -> context.result("OK"));
        config.routes.exception(InvalidRequestException.class, (e, context) -> badRequest(context, e));
    }

    private static void primes(Context context) {
        Output output = new CalculatePrimeSeriesUseCase(new GsonSeriesSerializer()).execute(new ContextInput(context));
        context.status(200).contentType("application/json").result(output.result());
    }

    private static void badRequest(Context context, InvalidRequestException e) {
        context.status(400).contentType("application/json").result(new Gson().toJson(Map.of("error", e.getMessage())));
    }
}