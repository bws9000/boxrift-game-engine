package com.burtsnyder.boxrift.blockengine.core.engine.state.gates;

/** Holds the phase and remaining delay for one transition key. */
public final class TransitionState<K> {
    private double remainingSeconds;

    private final K key;
    private TransitionPhase phase = TransitionPhase.DISARMED;
    private int remainingTicks = 0;

    /** Creates a disarmed state for the key. */
    TransitionState(K key) {
        this.key = key;
    }

    /** Returns the associated key. */
    public K key() { return key; }
    /** Returns the current phase. */
    public TransitionPhase phase() { return phase; }
    /** Returns the remaining delay in ticks. */
    public int remainingTicks() { return remainingTicks; }

    /** Moves a disarmed transition into the armed phase. */
    void arm() {
        if (phase == TransitionPhase.DISARMED) {
            phase = TransitionPhase.ARMED;
        }
    }

    /** Starts or extends a delay while armed or delaying. */
    void delay(int ticks) {
        if (phase == TransitionPhase.ARMED || phase == TransitionPhase.DELAYING) {
            remainingTicks = Math.max(remainingTicks, ticks);
            phase = TransitionPhase.DELAYING;
        }
    }

    /** Makes an armed state ready or decrements a delay toward readiness. */
    void tick() {
        // ifarmed and no delay was requested, it becomes ready
        if (phase == TransitionPhase.ARMED) {
            phase = TransitionPhase.READY;
            return;
        }

        if (phase == TransitionPhase.DELAYING) {
            remainingTicks--;
            if (remainingTicks <= 0) {
                phase = TransitionPhase.READY;
            }
        }
    }

    /** Marks a ready transition consumed and returns whether it was consumed. */
    boolean consume() {
        if (phase == TransitionPhase.READY) {
            phase = TransitionPhase.CONSUMED;
            return true;
        }
        return false;
    }

    /** Resets the phase and remaining delay. */
    void reset() {
        phase = TransitionPhase.DISARMED;
        remainingTicks = 0;
    }
}

