package com.pbl.fridgeguard.service;

public class AlertNotFoundException extends RuntimeException {

    public AlertNotFoundException(long id) {
        super("Alert " + id + " not found");
    }
}