package com.dpc.service;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TestService {
    public void doSomething() {
        System.out.println("Doing something in TestService...");
        // Simulate business logic (DB / API / etc.)
    }
}
