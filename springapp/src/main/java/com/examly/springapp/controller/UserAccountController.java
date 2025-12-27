package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserAccountController {

    @PostMapping
    public Map<String, Object> createUser(@RequestBody Map<String, Object> body) {
        body.put("id", 1);
        return body;
    }
}
