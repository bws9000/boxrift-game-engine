package com.burtsnyder.boxrift.blockengine.core.engine.state.gates;

/**
 * Tracks when a keyed game transition is eligible to happen.
 *
 * <p>Rules can arm a key and optionally delay it. A gate tick moves an armed
 * transition to ready, or counts down its delay; a later rule can consume a
 * ready transition. For example, row-clear eligibility arms a row key and
 * the row-clear mutation consumes it once it is ready.
 *
 * <p>Gate implementations differ in how many keys they retain and when they
 * reset. See {@link SingleActiveTransitionGate} and {@link MultiKeyPersistentGate}.
 *
 * @param <K> the type of key identifying a transition
 */
public interface TransitionGate<K extends TransitionKey> {

    /** Declares a transition eligible to progress. */
    void arm(K key);

    /** Requests a delay, in simulation ticks, for an armed transition. */
    void delay(K key, int ticks);

    /** Returns whether the key's transition is ready to consume. */
    boolean isReady(K key);

    /** Consumes a ready transition and returns true; otherwise returns false. */
    boolean consumeIfReady(K key);

    /** Returns the current phase for the key. */
    TransitionPhase phase(K key);

    /** Advances or resets transitions according to this gate's policy. */
    void tick();

    /** Discards the transition for the key, if tracked. */
    void reset(K key);
}

