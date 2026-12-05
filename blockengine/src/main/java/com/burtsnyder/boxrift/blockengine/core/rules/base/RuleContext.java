package com.burtsnyder.boxrift.blockengine.core.rules.base;

import com.burtsnyder.boxrift.blockengine.core.engine.FrameState;
import com.burtsnyder.boxrift.blockengine.core.input.FrameInput;

import java.util.EnumSet;

/**
 * Per-frame information shared by rules: queued input, current and previous
 * frame facts, and temporary inhibitions such as suppressed gravity.
 *
 * <p>The clock assigns the frame references before rules run, then calls
 * {@link #reset()} to clear inhibitions and any unconsumed input. Reset does
 * not clear the frame references themselves.
 */
public final class RuleContext {

    public enum Inhibition { GRAVITY }

    private final EnumSet<Inhibition> inhibitions =
            EnumSet.noneOf(Inhibition.class);

    private final FrameInput input;
    private FrameState currentFrame;
    private FrameState previousFrame;



    /** Creates a context backed by the supplied frame input queue. */
    public RuleContext(FrameInput input) {
        this.input = input;
    }

    /** Returns the queue from which rules consume this frame's actions. */
    public FrameInput input() {
        return input;
    }

    /** Adds an inhibition for the current frame. */
    public void inhibit(Inhibition i) {
        inhibitions.add(i);
    }

    /** Returns whether the inhibition was set during this frame. */
    public boolean isInhibited(Inhibition i) {
        return inhibitions.contains(i);
    }





    /** Sets the frame references available to rules during the next scheduler run. */
    public void beginFrame(FrameState current, FrameState previous) {
        this.currentFrame = current;
        this.previousFrame = previous;
    }

    /** Returns the frame being processed. */
    public FrameState currentFrame() {
        return currentFrame;
    }

    /** Returns the previous frame. */
    public FrameState previousFrame() {
        return previousFrame;
    }





    /** Clears inhibitions and any unconsumed actions. */
    public void reset() {
        inhibitions.clear();

        input.clear();
    }

    /** Creates a context with an empty input queue for tests. */
    public static RuleContext test() {
        return new RuleContext(new FrameInput());
    }


}


