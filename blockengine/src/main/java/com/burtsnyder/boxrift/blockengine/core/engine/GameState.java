package com.burtsnyder.boxrift.blockengine.core.engine;

import com.burtsnyder.boxrift.blockengine.config.BlockScale;
import com.burtsnyder.boxrift.blockengine.core.board.Grid;
import com.burtsnyder.boxrift.blockengine.core.engine.base.AbstractGameState;
import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.DefaultTransitionGate;
import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.MultiKeyPersistentGate;
import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.SingleActiveTransitionGate;
import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.TransitionGate;
import com.burtsnyder.boxrift.blockengine.core.block.Coord;
import com.burtsnyder.boxrift.blockengine.core.rules.transitions.LockKey;
import com.burtsnyder.boxrift.blockengine.core.rules.transitions.RowClearKey;
import com.burtsnyder.boxrift.blockengine.core.engine.state.GameMode;
import com.burtsnyder.boxrift.blockengine.core.rules.transitions.VoidKey;


import java.util.List;

/**
 * Mutable state shared by the rules for one game.
 *
 * <p>The inherited state holds the grid, active piece, tick counter, and
 * other game data. This class also owns transition gates: the spawn and lock
 * gates track one active key, while the row-clear gate can track several rows
 * at once. The scheduler advances these gates once during each tick.
 *
 * @see com.burtsnyder.boxrift.blockengine.core.rules.RuleScheduler
 */
public class GameState extends AbstractGameState {
    //private LockKey lockKey;

    private final TransitionGate<LockKey> lockGate =
            new SingleActiveTransitionGate<>();

    private final TransitionGate<RowClearKey> rowClearGate =
            new MultiKeyPersistentGate<>();

    private final TransitionGate<VoidKey> spawnGate =
            new SingleActiveTransitionGate<>();

    /** Returns the gate coordinating piece spawning. */
    public TransitionGate<VoidKey> spawnGate() {
        return spawnGate;
    }


    /** Returns the gate tracking pending row-clear transitions. */
    public TransitionGate<RowClearKey> rowClearGate() {
        return rowClearGate;
    }

    /** Returns the gate coordinating the active piece's lock delay. */
    public TransitionGate<LockKey> lockGate() {
        return lockGate;
    }


    @Override
    public void tickTransitions() {
        rowClearGate.tick();
        lockGate.tick();
        spawnGate.tick();
    }

    private long nextPieceId = 1;
    private long nextGroupId = 1;

    /** Creates a classic-mode state with an empty grid and medium scale. */
    public GameState(int cols, int rows) {
        super(
                new Grid(cols, rows),
                GameMode.CLASSIC,
                BlockScale.MEDIUM
        );
    }

    /*public GameState(int cols, int rows) {
        super(new Grid(cols, rows), GameMode.CLASSIC);
        //this.rowClearGate = new RowClearGate(600); // blinker
    }*/

    /** Returns and increments the next group identifier. */
    public long generateNextGroupId() {
        return nextGroupId++;
    }

    /** Returns and increments the next piece identifier. */
    public long generateNextPieceId() {
        return nextPieceId++;
    }

    /** Returns the configured candidate offsets for a rotation. */
    public List<Coord> getRotationMoves() {
        return List.of(
                new Coord(0, 0),
                new Coord(1, 0),
                new Coord(-1, 0),
                new Coord(0, -1)
        );
    }


    /** Marks that player movement intent occurred in the current tick. */
    public void markPlayerIntentThisTick() {
        movedThisTick = true;
    }


    /** Copies the active piece's in-bounds blocks onto the grid and clears it. */
    public void lockActivePieceAndDisassemble() {

        if (activePiece == null) {
            return;
        }


        var origin = activePiece.getOrigin();
        activePiece.getBlocks().forEach(block -> {
            int x = origin.x() + block.position().x();
            int y = origin.y() + block.position().y();
            if (grid.inBounds(x, y)) {
                grid.placeBlock(x, y, block);
            }
        });

        clearActivePiece();


    }


    /** Tests whether the active piece can move horizontally by the given amount. */
    public boolean canMoveHorizontally(int dx) {
        var piece = getActivePiece();
        if (piece == null) return false;

        var moved = piece.move(dx, 0);
        return grid.canPlace(moved);
    }


    /** Currently assigns a local flag only; it does not persist a game-over state. */
    public void setGameOver() {
        boolean gameOver = true;
    }

}

