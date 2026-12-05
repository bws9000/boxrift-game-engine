package com.burtsnyder.boxrift.blockengine.core.rules.base;

/** Scheduler stages for sensing, input intent, simulation, and state changes. */
public enum RuleDomainEnum {
    SENSE,
    INTENT,
    SIMULATION,
    ENGINE,
    RESOLUTION,
    MUTATION
}

