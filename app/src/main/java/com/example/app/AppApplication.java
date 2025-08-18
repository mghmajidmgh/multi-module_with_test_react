package com.example.app;

import com.example.library.GreetingService;
import org.example.lib1.Tt;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class AppApplication {

    private final GreetingService greetingService = new GreetingService();
    private final Tt tt = new Tt();

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable("name") String name) {
        return greetingService.greet(name);
    }

    public static void main(String[] args) {
        SpringApplication.run(AppApplication.class, args);
    }
}
