package com.example.app;

import com.example.app.auth.AppUser;
import com.example.app.entities.Person;
import com.example.app.repositories.AppUserRepository;
import com.example.app.repositories.PersonRepository;
import com.example.library.GreetingService;
import org.example.lib1.Tt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class AppApplication  implements CommandLineRunner {

    private final GreetingService greetingService = new GreetingService();
    private final Tt tt = new Tt();

    @Autowired
    AppUserRepository appUserRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/hello/{name}")
    public String hello(@PathVariable("name") String name) {
        return greetingService.greet(name);
    }

    public static void main(String[] args) {
        SpringApplication.run(AppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        appUserRepository.save(new AppUser("admin", passwordEncoder.encode("admin")));
    }
}
