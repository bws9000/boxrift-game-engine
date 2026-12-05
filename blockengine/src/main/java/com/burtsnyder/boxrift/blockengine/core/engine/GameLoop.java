package com.burtsnyder.boxrift.blockengine.core.engine;

import com.burtsnyder.boxrift.blockengine.core.board.Grid;
import com.burtsnyder.boxrift.blockengine.core.input.InputBus;
import com.burtsnyder.boxrift.blockengine.platform.interfaces.GameRenderer;

/**
 * Abstract class representing the main game loop.
 *
 * @see GameManager
 * @see GameRenderer
 */
public abstract class GameLoop {
    protected final InputBus inputBus;
    protected final int blockSize;
    protected final int col;
    protected final int row;
    protected final GameManager manager;
    protected GameRenderer renderer;

    /** Sets the renderer used by {@link #updateView()}. */
    public void setRenderer(GameRenderer renderer) {
        this.renderer = renderer;
    }

    /** Invokes the configured renderer if present. */
    public void updateView() {
        if (renderer != null) {
            renderer.render(manager.getState());
        }
    }

    /** Creates the loop and a new manager; the supplied grid is currently unused. */
    public GameLoop(int blockSize, int col, int row, InputBus inputBus, Grid grid) {
        this.blockSize = blockSize;
        this.col = col;
        this.row = row;
        this.inputBus = inputBus;
        this.manager = new GameManager(col, row);
    }

    /** Returns the manager that owns this loop's state and rules. */
    public GameManager getManager() {
        return manager;
    }

    /** Starts the platform-specific loop. */
    public abstract void start();

}
