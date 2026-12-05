package com.burtsnyder.boxrift.blockengine.core.input;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.function.Predicate;

/**
 * Queues input actions for a simulation frame. Rules can consume the first
 * action matching a predicate; remaining actions are cleared after the frame.
 */
public final class FrameInput {
    private final Deque<InputAction> queue = new ArrayDeque<>();

    /** Appends the actions in iteration order. */
    public void enqueue(Iterable<InputAction> actions) {
        for (var a : actions) queue.addLast(a);
    }


    /** Removes the first matching action and returns whether one was found. */
    public boolean consumeIf(Predicate<InputAction> p) {
        for (Iterator<InputAction> it = queue.iterator(); it.hasNext();) {
            var a = it.next();
            if (p.test(a)) { it.remove(); return true; }
        }
        return false;
    }
    /** Removes all remaining actions. */
    public void clear() { queue.clear(); }
}
