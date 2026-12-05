package com.burtsnyder.boxrift.blockengine.core.input.keyboard;

import com.burtsnyder.boxrift.blockengine.core.input.*;

import java.util.ArrayList;
import java.util.List;

/** Turns press/release signals into frame actions with delayed automatic repeat. */
public class KeyboardInputSystem {
    private final InputBus inputBus;
    private final long das;
    private final long arr;

    private InputAction heldMove = null;
    private boolean initialDelayDone = false;
    private long firstHeldAt = 0;
    private long lastRepeatAt = 0;

    /** Configures the input bus, initial repeat delay, and repeat interval in milliseconds. */
    public KeyboardInputSystem(InputBus inputBus, long dasMs, long arrMs) {
        this.inputBus = inputBus;
        this.das = dasMs * 1_000_000L;
        this.arr = arrMs * 1_000_000L;
    }

    /**
     * Processes pending {@link InputSignal}s and applies DAS/ARR timing
     * to generate the actions for this frame. The supplied time is in nanoseconds.
     */
    public List<InputAction> update(long now) {
        List<InputAction> out = new ArrayList<>();

        for (InputSignal s; (s = inputBus.poll()) != null; ) {
            switch (s.kind()) {
                //case ONE_SHOT -> out.add(s.action());
                case PRESS -> onPress(s.action(), now);
                case RELEASE -> onRelease(s.action());
            }
        }

        // DAS ARR
        if (heldMove != null) {
            if (!initialDelayDone) {
                // keypress triggered
                out.add(heldMove);
                initialDelayDone = true;
                lastRepeatAt = now;
            } else {
                // Holding key down
                if (now - firstHeldAt >= das) {
                    if (now - lastRepeatAt >= arr) {
                        out.add(heldMove);
                        lastRepeatAt = now;
                    }
                }
            }
        }
        return out;
    }

    /** Starts tracking a supported held action and its initial press time. */
    private void onPress(InputAction action, long now) {
        switch (action) {
            case MOVE_LEFT, MOVE_RIGHT, SOFT_DOWN, MOVE_UP -> {
                heldMove = action;
                initialDelayDone = false;
                firstHeldAt = now;
            }
            default -> {}
        }
    }

    /** Stops tracking the action if it is the one currently held. */
    private void onRelease(InputAction action) {
        if (heldMove == action) {
            heldMove = null;
            initialDelayDone = false;
        }
    }
}
