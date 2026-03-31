package com.example.spring_boot_demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.spring_boot_demo.model.user;
import com.example.spring_boot_demo.entity.userentity;
import com.example.spring_boot_demo.repositories.UserRepository;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/users")
public class usercontroller {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;  // ✅ Inject encoder

    // ================= GET ALL USERS =================
    @GetMapping
    public List<user> getUsers() {

        return userRepository.findAll()
                .stream()
                .map(u -> new user(
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getRole()
                ))
                .toList();
    }

    // ================= CREATE USER =================
    @PostMapping
    public userentity createUser(@RequestBody userentity user) {

        // ✅ Encode password before saving
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    // ================= GET USER BY ID =================
    @GetMapping("/{id}")
    public ResponseEntity<userentity> getUserById(@PathVariable Long id) {

        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ================= UPDATE USER =================
    @PutMapping("/{id}")
    public ResponseEntity<userentity> updateUser(
            @PathVariable Long id,
            @RequestBody userentity user) {

        return userRepository.findById(id)
                .map(existingUser -> {

                    existingUser.setName(user.getName());
                    existingUser.setEmail(user.getEmail());

                    // ✅ Encode password only if provided
                    if (user.getPassword() != null &&
                            !user.getPassword().isEmpty()) {
                        existingUser.setPassword(
                                passwordEncoder.encode(user.getPassword())
                        );
                    }

                    existingUser.setRole(user.getRole());

                    return ResponseEntity.ok(
                            userRepository.save(existingUser)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ================= DELETE USER =================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {

        if (!userRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        userRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
