package com.mkomarov;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Scope(scopeName = "prototype")
public class UniqueIdGenerator {
    private final String id;

    public UniqueIdGenerator() {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        System.out.println("New UniqueIdGenerator instance created with ID: " + id);
    }

    public String getId() {
        return id;
    }
}
