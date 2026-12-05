package com.burtsnyder.boxrift.blockengine.rules.boxriftGame;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;
import com.burtsnyder.boxrift.blockengine.core.input.InputAction;
import com.burtsnyder.boxrift.blockengine.core.rules.base.BaseRule;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleContext;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleDomainEnum;
import com.burtsnyder.boxrift.blockengine.core.rules.interfaces.PlayerIntentMovementRule;

/** Consumes left/right actions, moving the piece where permitted and inhibiting gravity after a move. */
public class LateralMoveRule extends BaseRule {

    /** Creates the rule for the supplied game state. */
    public LateralMoveRule(GameState state) {
        super(state);
    }

    @Override
    public RuleDomainEnum domain() {
        return RuleDomainEnum.INTENT;
    }

    @Override
    public int priority() {
        return 0;
    }

    /** Consumes horizontal actions and inhibits gravity when at least one move succeeds. */
    @Override
    public void apply(GameState state, RuleContext ctx) {

        boolean movedAny = false;

        while (true) {
            boolean moved =
                    ctx.input().consumeIf(a -> a == InputAction.MOVE_LEFT)
                            && tryMove(state, -1)
                            || ctx.input().consumeIf(a -> a == InputAction.MOVE_RIGHT)
                            && tryMove(state, 1);

            if (!moved) break;
            movedAny = true;
        }

        if (movedAny) {
            ctx.inhibit(RuleContext.Inhibition.GRAVITY);
        }
    }

    /** Moves an active piece horizontally when the target position is free. */
    private boolean tryMove(GameState state, int dx) {

        var p = state.getActivePiece();
        if (p == null) return false;

        if (!state.canMoveHorizontally(dx)) return false;

        state.setActivePiece(p.move(dx, 0));
        return true;
    }


}
