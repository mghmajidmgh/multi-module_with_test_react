package com.example.app.controller;

import com.example.app.auth.JwtUtil;
import com.example.app.entities.Person;
import com.example.app.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {
    @Autowired
    private PersonRepository repo;

    @GetMapping
    public List<Person> getAll(@RequestHeader("Authorization") String authHeader) {
        // token format: "Bearer <token>"
        String token = authHeader.substring(7);
        // validate (throws if invalid)
        new JwtUtil().extractUsername(token);
        return repo.findAll();
    }
}
