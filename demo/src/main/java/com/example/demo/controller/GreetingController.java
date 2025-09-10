package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;


@RestController
@RequestMapping("/api")
public class GreetingController {

    private final ConcurrentHashMap<Long, String> greetings = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/greeting")
    public String greet(@RequestParam(defaultValue = "World") String name) {
        return "Hello, " + name + "!";
    }

    @PostMapping("/greeting")
    public String createGreeting(@RequestBody String name) {
        long id = counter.incrementAndGet();
        greetings.put(id, name);
        return "Hello, " + name + "! (id=" + id + ")";
    }

    // @PutMapping("/greeting/{id}")
    // public String updateGreeting(@PathVariable Long id, @RequestBody String name) {
    //     if (greetings.containsKey(id)) {
    //         greetings.put(id, name);
    //         return "Updated: Hello, " + name + "! (id=" + id + ")";
    //     } else {
    //         return "Greeting with id=" + id + " not found!";
    //     }
    // }

    // @DeleteMapping("/greeting/{id}")
    // public String deleteGreeting(@PathVariable Long id) {
    //     if (greetings.containsKey(id)) {
    //         greetings.remove(id);
    //         return "Deleted greeting with id=" + id;
    //     } else {
    //         return "Greeting with id=" + id + " not found!";
    //     }
    // }

    @PutMapping("/greeting/{id}")
    public ResponseEntity<String> updateGreeting(@PathVariable Long id, @RequestBody String name) {
        if (greetings.containsKey(id)) {
            greetings.put(id, name);
            return ResponseEntity.ok("Updated: Hello, " + name + "! (id=" + id + ")");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Greeting with id=" + id + " not found!");
        }
    }

    @DeleteMapping("/greeting/{id}")
    public ResponseEntity<String> deleteGreeting(@PathVariable Long id) {
        if (greetings.containsKey(id)) {
            greetings.remove(id);
            return ResponseEntity.ok("Deleted greeting with id=" + id);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Greeting with id=" + id + " not found!");
        }
    }

}
