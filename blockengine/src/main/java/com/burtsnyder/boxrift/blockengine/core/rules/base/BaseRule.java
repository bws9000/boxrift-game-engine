package com.burtsnyder.boxrift.blockengine.core.rules.base;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;
import com.burtsnyder.boxrift.blockengine.core.rules.interfaces.Rule;

/** Base class for a rule associated with a game state and a scheduler domain. */
public abstract class BaseRule implements Rule {
    /** Returns the stage in which the scheduler runs this rule. */
    public abstract RuleDomainEnum domain();
    protected final GameState state;
    protected final RuleContext ruleContext;

    /** Creates a rule associated with the given game state. */
    public BaseRule(GameState state) {
        this.ruleContext = null;
        this.state = state;
    }

    /** Returns whether the scheduler should run this rule; defaults to true. */
    public boolean isEligible(GameState state, RuleContext ctx) {
        return true; // default
    }

    @Override
    public abstract void apply(GameState state, RuleContext ctx);
}

