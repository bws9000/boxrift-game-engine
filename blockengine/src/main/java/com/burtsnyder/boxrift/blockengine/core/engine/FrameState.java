package com.burtsnyder.boxrift.blockengine.core.engine;


/**
 * Facts recorded for a single simulation frame and available to rules through
 * the current and previous frame in the rule context.
 */
public final class FrameState {

    private boolean gravityBlocked;

    /** Returns whether rules recorded blocked downward movement in this frame. */
    public boolean gravityBlocked() {
        return gravityBlocked;
    }

    /** Sets the frame's blocked-gravity observation. */
    public void setGravityBlocked(boolean gravityBlocked) {
        this.gravityBlocked = gravityBlocked;
    }
}

