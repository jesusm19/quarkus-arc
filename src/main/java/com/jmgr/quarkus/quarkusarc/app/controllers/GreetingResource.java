package com.jmgr.quarkus.quarkusarc.app.controllers;

import com.jmgr.quarkus.quarkusarc.app.models.GreetingResponse;
import com.jmgr.quarkus.quarkusarc.app.services.GreetingService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
@Produces(MediaType.APPLICATION_JSON)
public class GreetingResource {

    private final GreetingService greetingService;

    public GreetingResource(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GET
    public GreetingResponse hello() {
        return new GreetingResponse(greetingService.greeting());
    }
}
