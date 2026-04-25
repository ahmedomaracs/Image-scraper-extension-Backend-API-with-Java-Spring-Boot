package com.omara.ImageScrapper.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;

@RestController
@RequestMapping("/api/images")
@CrossOrigin
public class ImageController {

    @PostMapping
    public Map<String, Object> receiveImages(@RequestBody List<String> images) {
        System.out.println("===== Request Received =====");

        Set<String> unique = new HashSet<>(images);

        Map<String, Object> response = new HashMap<>();

        response.put("totalReceived", images.size());
        response.put("uniqueImages", unique.size());
        response.put("duplicatesRemoved", images.size() - unique.size());
        response.put("status", "success");

        System.out.println(response);
        return response;
    }
}