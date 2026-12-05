package com.burtsnyder.boxrift.blockengine.core.engine.base;

import com.burtsnyder.boxrift.blockengine.config.BlockScale;
import com.burtsnyder.boxrift.blockengine.core.actor.Boxriftle;
import com.burtsnyder.boxrift.blockengine.core.board.Grid;
import com.burtsnyder.boxrift.blockengine.core.block.Coord;
import com.burtsnyder.boxrift.blockengine.core.engine.state.GameMode;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Shared mutable board, active-piece, and per-tick data for a game state. */
public abstract class AbstractGameState {

    public long tick = 0;
    private boolean structureDirty = false;
    protected final Grid grid;
    protected Boxriftle activePiece;
    protected Coord originAtTickStart;
    protected boolean movedThisTick;

    protected final GameMode gameMode;

    protected final BlockScale blockScale;

    protected AbstractGameState(Grid grid, GameMode mode, BlockScale scale) {
        this.grid = grid;
        this.gameMode = mode;
        this.blockScale = scale;
    }

    /** Returns the configured block scale. */
    public BlockScale blockScale() {
        return blockScale;
    }

    protected final Map<Integer, Long> blinkStartFrame = new HashMap<>();
    //public static final int MAX_BLINK_TICKS = 200;

    /** Returns the grid containing locked blocks. */
    public Grid getGrid() {
        return grid;
    }

    // gravity result for this tick
    protected boolean downwardBlockedThisTick;

    /** Returns the current mode used by transition policies. */
    public GameMode gameMode() {
        return gameMode;
    }

    /** Increments the tick, resets per-tick flags, and records the supplied piece's origin. */
    public void beginTickInternal(Boxriftle activePiece) {
        tick++;
        movedThisTick = false;
        downwardBlockedThisTick = false;
        originAtTickStart = activePiece != null
                ? activePiece.getOrigin()
                : null;
    }

    /** Returns whether the active piece can be placed after the requested translation. */
    public boolean canMoveActive(int dx, int dy) {
        if (activePiece == null) return false;
        return grid.canPlace(activePiece.move(dx, dy));
    }

    /** Returns whether the grid can accommodate the candidate piece. */
    public boolean canSpawn(Boxriftle piece) {
        return grid.canPlace(piece);
    }

    /** Returns the default origin near the horizontal center, two rows above the grid. */
    public Coord getDefaultSpawnOrigin() {
        int spawnX = (grid.getWidth() / 2) - 1;
        int spawnY = -2;
        return new Coord(spawnX, spawnY);
    }



    //active pieces
    /** Returns the current falling piece, or {@code null} if there is none. */
    public Boxriftle getActivePiece() {
        return activePiece;
    }

    /** Replaces the active piece. */
    public void setActivePiece(Boxriftle piece) {
        this.activePiece = piece;
    }

    /** Removes the active piece from the state. */
    public void clearActivePiece() {
        this.activePiece = null;
    }

    /** Marks the board structure as changed so the collapse rule can process it. */
    public void markStructureDirty() {
        structureDirty = true;
    }

    /** Returns whether the board structure needs collapse processing. */
    public boolean isStructureDirty() {
        return structureDirty;
    }

    /** Clears the structure-dirty flag. */
    public void clearStructureDirty() {
        structureDirty = false;
    }






    /** Records the tick at which a row's blink began. */
    public void markBlinkStarted(int row, long frame) {
        blinkStartFrame.put(row, frame);
    }
/*    public void clearBlink(int row) {
        blinkStartFrame.remove(row);
    }*/

    /** Returns the recorded blink start for a row, if present. */
    public Optional<Long> getBlinkStartFrame(int row) {
        return Optional.ofNullable(blinkStartFrame.get(row));
    }

    /** Advances the transition gates owned by the concrete state. */
    public abstract void tickTransitions();
}


