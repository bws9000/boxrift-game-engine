package com.burtsnyder.boxrift.blockengine.core.engine.timer;

/** Drives the game simulation in discrete steps. */
public interface SimulationClock {
    /** Advances the simulation once. */
    void step();
}

