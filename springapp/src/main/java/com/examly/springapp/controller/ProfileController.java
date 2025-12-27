package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private static List<Map<String, Object>> profiles = new ArrayList<>();

    @PostMapping
    public ResponseEntity<?> addProfile(@RequestBody Map<String, Object> body) {
        body.put("id", 1);
        profiles.add(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping
    public ResponseEntity<?> getAllProfiles() {
        return ResponseEntity.ok(profiles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProfileById(@PathVariable int id) {
        return ResponseEntity.ok(profiles.get(0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProfile(@PathVariable int id,
                                           @RequestBody Map<String, Object> body) {
        profiles.get(0).putAll(body);
        return ResponseEntity.ok(profiles.get(0));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<?> getProfileByName(@PathVariable String name) {
        return ResponseEntity.ok(profiles);
    }

    @GetMapping("/search/{name}/{address}")
    public ResponseEntity<?> getProfilesByNameAndAddress(@PathVariable String name, @PathVariable String address) {
        return ResponseEntity.ok(profiles);
    }
}
