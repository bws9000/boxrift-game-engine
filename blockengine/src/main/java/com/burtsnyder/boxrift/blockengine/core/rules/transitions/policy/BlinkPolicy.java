package com.burtsnyder.boxrift.blockengine.core.rules.transitions.policy;

/** Determines whether a blinking row should be visible at a given tick. */
public interface BlinkPolicy {
    /** Returns visibility for a current tick and the row's starting tick. */
    boolean isVisible(long tick, long blinkStartTick);
}

