package com.payments.sdk;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Payments SDK - Java client for the Payments API.
 */
public class PaymentsClient {

    private static final String BASE_URL = "https://api.payments.example.com";
    private final HttpClient client = HttpClient.newHttpClient();
    private final String apiKey;

    public PaymentsClient(String apiKey) {
        this.apiKey = apiKey;
    }

    public String createPayment(int amount, String currency, String customerId, String idempotencyKey) throws Exception {
        String json = String.format(
            "{\"amount\": %d, \"currency\": \"%s\", \"customer_id\": \"%s\", \"idempotency_key\": \"%s\"}",
            amount, currency, customerId, idempotencyKey
        );

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/v1/payments"))
            .header("Content-Type", "application/json")
            .header("Authorization", "Bearer " + apiKey)
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public String getPayment(String paymentId) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/v1/payments/" + paymentId))
            .header("Authorization", "Bearer " + apiKey)
            .GET()
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public String createRefund(String paymentId, String idempotencyKey, Integer amount) throws Exception {
        String json;
        if (amount != null) {
            json = String.format("{\"payment_id\": \"%s\", \"idempotency_key\": \"%s\", \"amount\": %d}", paymentId, idempotencyKey, amount);
        } else {
            json = String.format("{\"payment_id\": \"%s\", \"idempotency_key\": \"%s\"}", paymentId, idempotencyKey);
        }

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/v1/refunds"))
            .header("Content-Type", "application/json")
            .header("Authorization", "Bearer " + apiKey)
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
