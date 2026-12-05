
package com.burtsnyder.boxrift.blockengine.core.rules.interfaces;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleContext;

/** A unit of game behavior applied to shared game state. */
public interface Rule {
    /** Returns the rule's declared priority; the current scheduler does not sort by it. */
    int priority();
    /** Applies the rule to the given state using the frame's shared context. */
    void apply(GameState state, RuleContext ctx);
    /** Applies the rule with a null context; only safe for rules that do not use it. */
    default void apply(GameState state) { apply(state, null); }
}



