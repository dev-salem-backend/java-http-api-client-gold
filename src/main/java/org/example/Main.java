package org.example;

import org.example.API.HttpApi;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        String exampleUrl = "https://www.goldapi.io/api/price/XAU/USD";
        HttpApi httpApi = new HttpApi();
        httpApi.sendRequest(exampleUrl);
        System.out.println("Yes");
    }
}