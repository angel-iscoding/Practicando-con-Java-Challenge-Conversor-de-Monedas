package Service;


import Model.ExchangeRateResponse;
import Utilities.ApiConfig;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeService {
    private final HttpClient httpClient;
    private final Gson gson;

    public ExchangeService() {
        this.httpClient = HttpClient.newHttpClient();
        this.gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
                .setPrettyPrinting()
                .create();
    }

    public double convertCurrency (String from, String to, double amount) throws  Exception {
        String url = String.format("%s%s/pair/%s/%s",
                ApiConfig.BASE_URL,
                ApiConfig.API_KEY,
                from,
                to
        );

        System.out.println(url);

        HttpRequest request = HttpRequest.newBuilder()
                .uri((URI.create((url))))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Respuesta: " + response.body());

        ExchangeRateResponse rateResponse = gson.fromJson(
                response.body(),
                ExchangeRateResponse.class
        );

        return rateResponse.getConversionRate() * amount;
    }
}
