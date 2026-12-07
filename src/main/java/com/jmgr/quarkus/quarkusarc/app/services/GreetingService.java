package com.jmgr.quarkus.quarkusarc.app.services;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class GreetingService {

    public String greeting() {
        return "Hola desde Quarkus";
    }
}
