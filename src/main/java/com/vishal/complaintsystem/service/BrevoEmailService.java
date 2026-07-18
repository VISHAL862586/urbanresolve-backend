package com.vishal.complaintsystem.service;



import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class BrevoEmailService {

   @Value("${brevo.api.key}")
private String apiKey;

    private final HttpClient httpClient = HttpClient.newHttpClient();

    public void sendEmail(String toEmail, String subject, String htmlContent)
            throws IOException, InterruptedException {

        ObjectMapper mapper = new ObjectMapper();

Map<String, Object> body = new HashMap<>();

body.put("sender", Map.of(
        "name", "UrbanResolve",
        "email", "urbanresolve.support1@gmail.com"
));

body.put("to", List.of(
        Map.of("email", toEmail)
));

body.put("subject", subject);
body.put("htmlContent", htmlContent);

String json = mapper.writeValueAsString(body);

System.out.println(json);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.brevo.com/v3/smtp/email"))
                .header("accept", "application/json")
                .header("api-key", apiKey)
                .header("content-type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Brevo Status: " + response.statusCode());
        System.out.println("Brevo Response: " + response.body());

        if (response.statusCode() >= 400) {
            throw new RuntimeException("Brevo API Error: " + response.body());
        }
    }
}