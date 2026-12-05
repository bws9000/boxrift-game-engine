package com.burtsnyder.boxrift.blockengine.core.engine.timer;


import com.burtsnyder.boxrift.blockengine.core.engine.FrameState;
import com.burtsnyder.boxrift.blockengine.core.engine.GameState;
import com.burtsnyder.boxrift.blockengine.core.input.FrameInput;
import com.burtsnyder.boxrift.blockengine.core.rules.RuleScheduler;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleContext;

/**
 * Advances the rules by one frame per call to {@link #step()}.
 *
 * <p>Each step creates a new frame, makes it and the preceding frame available
 * through the rule context, runs the scheduler, and clears frame input and
 * inhibitions. Persistent game data remains in {@link GameState}.
 */
public final class FrameSimulationClock implements SimulationClock {

    private final GameState state;
    private final RuleScheduler scheduler;
    private final RuleContext frameCtx;

    private FrameState currentFrame = new FrameState();

    /** Returns the most recently created frame, including after a step. */
    public FrameState getCurrentFrame() {
        return currentFrame;
    }

    /** Creates a clock that runs the supplied scheduler against the state and input. */
    public FrameSimulationClock(
            GameState state,
            RuleScheduler scheduler,
            FrameInput frameInput
    ) {
        this.state = state;
        this.scheduler = scheduler;
        this.frameCtx = new RuleContext(frameInput);
    }

    /** Starts a new frame, runs its rules, and clears temporary context. */
    @Override
    public void step() {

        FrameState previousFrame = currentFrame;
        currentFrame = new FrameState();

        frameCtx.beginFrame(currentFrame, previousFrame);

        scheduler.run(state, frameCtx);

        //state.tickMutations();
        frameCtx.reset();
    }
}

