package com.pbl.fridgeguard.service;

public class ApplianceNotFoundException extends RuntimeException {

    public ApplianceNotFoundException(long id) {
        super("Appliance " + id + " not found");
    }
}