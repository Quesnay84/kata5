package software.ulpgc.katas.infrastructure.adapters;

import com.google.gson.Gson;
import software.ulpgc.katas.infrastructure.Replica;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class ConsulRegistry {
    private final HttpClient client;
    private final URI uri;

    public ConsulRegistry(HttpClient client, URI uri) {
        this.client = client;
        this.uri = uri;
    }

    public void register(Replica replica) throws IOException, InterruptedException {
        HttpResponse<String> response = client.send(response(replica), HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() != 200) throw new  RuntimeException("Failed : HTTP error code : " + response.statusCode()
        + " : " + response.body());
    }

    private HttpRequest response(Replica replica) {
        return HttpRequest.newBuilder(uri.resolve("/v1/agent/service/register"))
                .PUT(HttpRequest.BodyPublishers.ofString(new Gson().toJson(registerInfo(replica))))
                .build();
    }

    private Map<String, Object> registerInfo(Replica replica) {
        return Map.of(
                "ID", replica.id(),
                "Name", replica.service(),
                "Address", replica.address(),
                "Port", replica.port(),
                "Check", Map.of("HTTP", replica.healthUrl(),
                        "Interval",
                        "2s",
                        "Timeout",
                        "1s",
                        "DeregisterCriticalServiceAfter",
                        "1m")
        );
    }

}
