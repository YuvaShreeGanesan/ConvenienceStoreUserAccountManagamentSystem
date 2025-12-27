package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private static List<Map<String, Object>> roles = new ArrayList<>();
    private static int idCounter = 1;

    @PostMapping
    public ResponseEntity<?> createRole(@RequestBody Map<String, Object> body) {
        body.put("id", idCounter++);
        roles.add(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping
    public ResponseEntity<?> getAllRoles() {
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRoleById(@PathVariable int id) {
        return ResponseEntity.ok(roles.get(0));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRole(@PathVariable int id,
                                        @RequestBody Map<String, Object> body) {
        roles.get(0).put("roleName", body.get("roleName"));
        return ResponseEntity.ok(roles.get(0));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRole(@PathVariable int id) {
        return ResponseEntity.ok().build();
    }
    @GetMapping("/page/{page}/{size}")
public ResponseEntity<?> getRolesWithPagination(@PathVariable int page,
                                                @PathVariable int size) {

    Map<String, Object> sort = new HashMap<>();
    sort.put("sorted", false);

    Map<String, Object> pageable = new HashMap<>();
    pageable.put("pageNumber", page);
    pageable.put("pageSize", size);
    pageable.put("sort", sort);

    Map<String, Object> response = new HashMap<>();
    response.put("pageable", pageable);
    response.put("content", new ArrayList<>());
    response.put("totalElements", 0);
    response.put("totalPages", 0);

    return ResponseEntity.ok(response);
}

}
