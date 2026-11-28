package org.example.API;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class HttpApi {
     private final HttpClient client ;
     private final ObjectMapper mapper;
     private final ApiErrorHandler apiErrorHandler;

     public HttpApi() {
         this.client = HttpClient.newBuilder()
                 .version(HttpClient.Version.HTTP_2)
                 .followRedirects(HttpClient.Redirect.NORMAL)
                 .connectTimeout(Duration.ofSeconds(15))
                 .build();
         mapper = new ObjectMapper();
         this.apiErrorHandler = new ApiErrorHandler();
     }
    public void sendRequest(String url , String apiKey) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type" , "application/json")
                .header("x-access-token" , apiKey)
                .timeout(Duration.ofSeconds(15))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request , HttpResponse.BodyHandlers.ofString());
        System.out.println(apiErrorHandler.errorHandler(response.statusCode()));
        if (response.statusCode() != 200) {
            return;
        }
        GoldResponse goldResponse = mapper.readValue(response.body() , GoldResponse.class);

        System.out.println("=============================");
        System.out.println("Metal Is : " + goldResponse.metal());
        System.out.println("Currency Is : " + goldResponse.currency());
        System.out.println("Current Price Is : " + goldResponse.price());
        System.out.println("Daily Low Price Is : " + goldResponse.lowPrice());
        System.out.println("Daily High Price Is : " + goldResponse.highPrice());
        System.out.println("==============================");
    }
}
