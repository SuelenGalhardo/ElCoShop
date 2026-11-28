package com.elcoshop.app.service;

import java.util.List;

import com.elcoshop.app.model.Greeting;
import com.elcoshop.app.repository.GreetingRepository;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    private final GreetingRepository repository;

    public GreetingService(GreetingRepository repository) {
        this.repository = repository;
    }

    public List<Greeting> findAll() {
        return repository.findAll();
    }

    public Greeting create(String message) {
        return repository.save(new Greeting(message));
    }
}
