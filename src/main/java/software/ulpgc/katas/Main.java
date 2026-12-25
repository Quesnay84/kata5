package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import software.ulpgc.katas.domain.InvalidRequestException;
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

    }
}