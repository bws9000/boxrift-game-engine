package com.burtsnyder.boxrift.blockengine.core.rules.interfaces;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;

/** Hooks for rules that track player movement intent. */
public interface PlayerIntentMovementRule {

    /** Returns the most recent intent tick as reported by the implementation. */
    long lastIntentTick();
    /** Notifies the rule of player intent for the given game state. */
    void onPlayerIntent(GameState state);

}


