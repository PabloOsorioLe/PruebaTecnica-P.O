package com.PruebaTecnica.PruebaTecnica;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    }
    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody User user) {
        if (!isValidEmail(user.getEmail())) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "El email tiene un formato inválido.");
            return ResponseEntity.badRequest().body(error);
        }
        boolean added = userService.addUser(user);

        if (added) {
            Map<String, String> resp = new HashMap<>();
            resp.put("message", "Usuario registrado exitosamente.");
            return ResponseEntity.ok(resp);
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "El email ya está registrado.");
            return ResponseEntity.badRequest().body(error);
        }
    }
    @GetMapping
    public List<User> listUsers() {
        return userService.getAllUsers();
    }
}
