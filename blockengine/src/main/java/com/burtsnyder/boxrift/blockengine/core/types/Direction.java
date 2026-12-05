package com.burtsnyder.boxrift.blockengine.core.types;

/** Logical movement directions with a configured enabled flag. */
public enum Direction {
    LEFT(true),
    RIGHT(true),
    DOWN(true),
    UP(false);

    private final boolean enabled;

    Direction(boolean enabled) {
        this.enabled = enabled;
    }
    /** Returns the direction's configured enabled flag. */
    public boolean isEnabled() {
        return enabled;
    }

}
