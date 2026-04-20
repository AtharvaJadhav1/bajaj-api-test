package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import java.util.*;

@RestController
public class SubmitController {

    @PostMapping("/submit")
    public String submitData(@RequestBody Map<String, String> request) {

        // 🔴 Replace this with actual Bajaj API URL given in test
        String url = "https://your-actual-api-url.com";

        RestTemplate restTemplate = new RestTemplate();

        try {
            // Send POST request to external API
            String response = restTemplate.postForObject(url, request, String.class);

            // Return response from external API
            return response;

        } catch (Exception e) {
            // Handle error properly
            return "Error: " + e.getMessage();
        }
    }
}