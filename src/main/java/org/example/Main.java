package org.example;

import org.example.API.AsyncApiRunner;
import org.example.API.HttpApi;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        HttpApi httpApi = new HttpApi();
        String apiKey = System.getenv("GOLD_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("GOLD_API_KEY environment variable is not set");
            return;
        }
        String exampleUrl = "https://www.goldapi.io/api/price/XAU/USD";
            CompletableFuture<Void> task1 = CompletableFuture.runAsync(() -> {
                try {
                    httpApi.sendRequest(exampleUrl, apiKey);
                }catch (Exception e){
                    System.out.println("Message : " + e.getMessage());
                }
            });
            CompletableFuture.allOf(task1)
                    .exceptionally(ex -> {
                        Throwable cause = ex.getCause() != null ? ex.getCause() : ex;
                        System.err.println(cause.getMessage());
                        return null;
                    }).join();
    }
}