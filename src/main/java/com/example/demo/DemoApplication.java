package com.example.demo;

import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.*;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner run() {
        return args -> {

            try {

                RestTemplate restTemplate = new RestTemplate();

                String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

                Map<String, String> request = new HashMap<>();
                request.put("name", "Atharva Jadhav");
                request.put("regNo", "ADT23SOCB0259");
                request.put("email", "atharvajadhav1190@email.com");

                Map<String, Object> response =
                        restTemplate.postForObject(url, request, Map.class);

                System.out.println("Response: " + response);

                if (response == null) {
                    System.out.println("Error: API response is null");
                    return;
                }

                String webhookUrl = (String) response.get("webhook");
                String accessToken = (String) response.get("accessToken");

                if (webhookUrl == null || accessToken == null) {
                    System.out.println("Error: Missing webhook or token");
                    return;
                }

                String finalQuery = "SELECT COUNT(*) FROM employees";

                String submitUrl = webhookUrl;

                HttpHeaders headers = new HttpHeaders();
                headers.setContentType(MediaType.APPLICATION_JSON);
                headers.set("Authorization", accessToken);

                Map<String, String> body = new HashMap<>();
                body.put("finalQuery", finalQuery);

                HttpEntity<Map<String, String>> entity =
                        new HttpEntity<>(body, headers);

                ResponseEntity<String> result =
                        restTemplate.postForEntity(submitUrl, entity, String.class);

                System.out.println("Final Response: " + result.getBody());

            } catch (Exception e) {
                System.out.println("Error occurred: " + e.getMessage());
            }
        };
    }
}