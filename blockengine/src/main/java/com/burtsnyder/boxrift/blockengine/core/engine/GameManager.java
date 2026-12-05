package com.burtsnyder.boxrift.blockengine.core.engine;

import com.burtsnyder.boxrift.blockengine.core.engine.timer.FrameSimulationClock;
import com.burtsnyder.boxrift.blockengine.core.engine.timer.SimulationClock;
import com.burtsnyder.boxrift.blockengine.core.input.FrameInput;
import com.burtsnyder.boxrift.blockengine.core.input.InputAction;
import com.burtsnyder.boxrift.blockengine.core.rules.RuleScheduler;
import com.burtsnyder.boxrift.blockengine.platform.interfaces.GameEngine;


/**
 * Owns a game instance's state, rules, input queue, and simulation clock.
 *
 * <p>A platform loop registers rules with {@link #getScheduler()}, enqueues
 * input actions, then calls {@link #tick()} to advance the game. Rendering is
 * the platform's responsibility; it reads the resulting {@link #getState()}.
 */
public class GameManager implements GameEngine {

    private final GameState state;
    private final RuleScheduler scheduler = new RuleScheduler();
    private final FrameInput frameInput = new FrameInput();
    private final SimulationClock clock;

    /** Creates a game with a grid of the given dimensions and an empty scheduler. */
    public GameManager(int col, int row) {
        this.state = new GameState(col, row);
        this.clock = new FrameSimulationClock(state, scheduler, frameInput);
    }

    /** Returns the mutable state for this game. */
    public GameState getState() {
        return state;
    }

    /** Returns the scheduler used to register and run game rules. */
    public RuleScheduler getScheduler() {
        return scheduler;
    }

    /** Adds player actions for rules to consume during the next tick. */
    public void enqueueActions(Iterable<InputAction> actions) {
        frameInput.enqueue(actions);
    }

    /** Resets per-tick state and runs one simulation step. */
    @Override
    public void tick() {
        state.beginTickInternal(state.getActivePiece()); // game state tick
        clock.step(); // simulation clock
    }
}
