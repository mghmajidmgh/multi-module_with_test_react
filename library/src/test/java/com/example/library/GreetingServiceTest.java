package com.example.library;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GreetingServiceTest {

    @Test
    public void testGreet() {
        GreetingService service = new GreetingService();
        String result = service.greet("Majid");
        assertEquals("Hello, Majid!", result);
    }
}
