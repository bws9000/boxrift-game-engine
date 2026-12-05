package com.burtsnyder.boxrift.blockengine.core.rules;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;
import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.TransitionPhase;
import com.burtsnyder.boxrift.blockengine.core.rules.base.BaseRule;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleContext;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleDomainEnum;
import com.burtsnyder.boxrift.blockengine.core.rules.transitions.LockKey;
import com.burtsnyder.boxrift.blockengine.core.rules.transitions.policy.LockKeyPolicy;

/** Arms and delays the active piece's lock gate while it is grounded. */
public final class LockEligibilityRule extends BaseRule {

    /** Creates the rule for the supplied game state. */
    public LockEligibilityRule(GameState state) {
        super(state);
    }

    @Override
    public RuleDomainEnum domain() {
        return RuleDomainEnum.ENGINE;
    }

    @Override
    public int priority() {
        return 0;
    }

    /** Resets the lock gate when airborne; otherwise arms it and starts the mode's lock delay. */
    @Override
    public void apply(GameState state, RuleContext ctx) {
        var piece = state.getActivePiece();
        if (piece == null) return;

        var key = LockKey.from(piece);
        boolean grounded = !state.canMoveActive(0, 1);

        if (!grounded) {
            state.lockGate().reset(key);
            return;
        }

        // touch every tick
        state.lockGate().arm(key);
        //e set delay once
        if (state.lockGate().phase(key) == TransitionPhase.ARMED) {
            state.lockGate().delay(key, LockKeyPolicy.lockDelayTicks(state.gameMode()));
        }
    }





}

