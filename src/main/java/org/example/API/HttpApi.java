package org.example.API;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class HttpApi {
    static final HttpClient client = HttpClient.newBuilder()
            .version(HttpClient.Version.HTTP_2)
            .followRedirects(HttpClient.Redirect.NORMAL)
            .connectTimeout(Duration.ofSeconds(15))
            .build();
    public void sendRequest(String url) throws IOException, InterruptedException {
        HttpRequest Request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type" , "Application/json")
                .header("x-access-token" , "goldapi-9eb11b6f654ede981d37bfad3fdda853-io")
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();
        HttpResponse<String> response = client.send(Request , HttpResponse.BodyHandlers.ofString());
        ObjectMapper mapper = new ObjectMapper();
        GoldResponse goldResponse = mapper.readValue(response.body() , GoldResponse.class);

        System.out.println("=============================");
        System.out.println("Metal : " + goldResponse.metal());
        System.out.println("Currency : " + goldResponse.currency());
        System.out.println("Current Price : " + goldResponse.price());
        System.out.println("Daily Low Price : " + goldResponse.lowPrice());
        System.out.println("Daily High Price : " + goldResponse.highPrice());
        System.out.println("==============================");
    }
}
