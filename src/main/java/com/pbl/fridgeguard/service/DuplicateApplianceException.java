package com.pbl.fridgeguard.service;

public class DuplicateApplianceException extends RuntimeException {

    public DuplicateApplianceException(String name) {
        super("Appliance with name '" + name + "' already exists");
    }
}