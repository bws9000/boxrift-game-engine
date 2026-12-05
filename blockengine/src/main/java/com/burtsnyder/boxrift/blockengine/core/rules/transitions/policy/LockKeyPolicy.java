package com.burtsnyder.boxrift.blockengine.core.rules.transitions.policy;


import com.burtsnyder.boxrift.blockengine.core.engine.state.GameMode;

/** Defines lock delay durations for each game mode. */
public final class LockKeyPolicy {
    /** Returns the lock delay in simulation ticks for the mode. */
    public static int lockDelayTicks(GameMode mode) {
        return switch (mode) {
            case CLASSIC -> 30;
            case SUPER_DUPER -> 120;
        };
    }
}


