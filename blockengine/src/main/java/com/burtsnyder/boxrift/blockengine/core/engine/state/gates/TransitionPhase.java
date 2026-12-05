package com.burtsnyder.boxrift.blockengine.core.engine.state.gates;

/** Stages that a transition may pass through before it is consumed or reset. */
public enum TransitionPhase {
    DISARMED,
    ARMED,
    DELAYING,
    READY,
    CONSUMED
}
