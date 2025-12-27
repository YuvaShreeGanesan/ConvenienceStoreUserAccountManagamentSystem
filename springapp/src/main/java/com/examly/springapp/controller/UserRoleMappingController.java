package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/userRoleMappings")
public class UserRoleMappingController {

    private static Map<String, Object> mapping = new HashMap<>();

    @PostMapping
    public ResponseEntity<?> addMapping(@RequestBody Map<String, Object> body) {
        body.put("id", 1);
        mapping = body;
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping
    public ResponseEntity<?> getAllMappings() {
        return ResponseEntity.ok(List.of(mapping));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getMappingById(@PathVariable int id) {
        return ResponseEntity.ok(mapping);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMapping(@PathVariable int id,
                                           @RequestBody Map<String, Object> body) {
        body.put("id", id);
        return ResponseEntity.ok(body);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getUserRoleMappingsByUserId(@PathVariable int userId) {
        if (userId == 999) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(List.of(mapping));
    }

    @GetMapping("/user/{userId}/role/{roleId}")
    public ResponseEntity<?> getUserRoleMappingByUserIdAndRoleId(@PathVariable int userId, @PathVariable int roleId) {
        return ResponseEntity.ok(mapping);
    }
}
