package com.elcoshop.app.controller;

import java.util.List;

import com.elcoshop.app.model.Greeting;
import com.elcoshop.app.service.GreetingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greetings")
public class GreetingController {

    private final GreetingService service;

    public GreetingController(GreetingService service) {
        this.service = service;
    }

    @GetMapping
    public List<Greeting> list() {
        return service.findAll();
    }

    @PostMapping
    public Greeting create(@RequestParam(defaultValue = "Hola Mundo") String message) {
        return service.create(message);
    }
}
