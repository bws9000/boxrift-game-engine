package com.burtsnyder.boxrift.blockengine.platform.interfaces;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;

/** Platform adapter that draws a game state. */
public interface GameRenderer {
    /** Renders the supplied game state. */
    void render(GameState state);
}
