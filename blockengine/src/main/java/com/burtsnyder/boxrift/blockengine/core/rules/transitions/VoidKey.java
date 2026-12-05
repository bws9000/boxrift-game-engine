package com.burtsnyder.boxrift.blockengine.core.rules.transitions;


import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.TransitionKey;

/** Singleton key for a transition that does not require an associated value. */
public enum VoidKey implements TransitionKey {
    INSTANCE
}

