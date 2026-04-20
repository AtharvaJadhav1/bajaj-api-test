package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class MainController {

    @PostMapping("/bfhl")
    public Map<String, Object> process(@RequestBody Map<String, List<String>> input) {

        List<String> data = input.get("data");
        if (data == null) data = new ArrayList<>();

        List<String> alphabets = new ArrayList<>();
        List<String> numbers = new ArrayList<>();

        for (String item : data) {
            if (item.matches("[a-zA-Z]+")) {
                alphabets.add(item);
            } else if (item.matches("[0-9]+")) {
                numbers.add(item);
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("user_id", "atharva_20042026");
        response.put("email", "your@email.com");
        response.put("roll_number", "123");

        response.put("alphabets", alphabets);
        response.put("numbers", numbers);

        return response;
    }
}