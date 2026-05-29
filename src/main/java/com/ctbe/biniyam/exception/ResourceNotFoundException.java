package com.ctbe.biniyam.exception;


public class ResourceNotFoundException extends RuntimeException {
    private final Long id;

    public ResourceNotFoundException(Long id) {
        // This message will be used as the "detail" in the JSON response
        super("Product " + id + " not found");
        this.id = id;
    }

    public Long getId() {
        return id;
    }
}