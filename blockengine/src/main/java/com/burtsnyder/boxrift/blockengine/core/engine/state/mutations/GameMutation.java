package com.burtsnyder.boxrift.blockengine.core.engine.state.mutations;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;

/** Package-local operation that changes a game state. */
interface GameMutation {
    /** Applies the mutation to a state. */
    void apply(GameState state);
}

