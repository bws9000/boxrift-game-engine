package com.burtsnyder.boxrift.blockengine.core.rules;

import com.burtsnyder.boxrift.blockengine.core.engine.GameState;
import com.burtsnyder.boxrift.blockengine.core.rules.base.BaseRule;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleContext;
import com.burtsnyder.boxrift.blockengine.core.rules.base.RuleDomainEnum;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Groups registered rules by domain and executes them once per game tick.
 *
 * <p>The order is SENSE, INTENT, SIMULATION, ENGINE, transition-gate tick,
 * RESOLUTION, then MUTATION. Within a domain, eligible rules run in the order
 * they were added. Although rules declare a {@code priority()}, this scheduler
 * does not currently sort or otherwise use that value.
 */
public final class RuleScheduler {

    private final Map<RuleDomainEnum, List<BaseRule>> rulesByDomain =
            new EnumMap<>(RuleDomainEnum.class);

    /** Creates an empty rule list for every domain. */
    public RuleScheduler() {
        for (RuleDomainEnum d : RuleDomainEnum.values()) {
            rulesByDomain.put(d, new ArrayList<>());
        }
    }

    /** Registers a rule in its declared domain; registration order matters. */
    public void addRule(BaseRule rule) {
        rulesByDomain.get(rule.domain()).add(rule);
    }

    /** Runs eligible rules and advances the state's transition gates. */
    public void run(GameState state, RuleContext ctx) {
        runDomain(RuleDomainEnum.SENSE, state, ctx);
        runDomain(RuleDomainEnum.INTENT, state, ctx);
        runDomain(RuleDomainEnum.SIMULATION, state, ctx);

        runDomain(RuleDomainEnum.ENGINE, state, ctx);

        state.tickTransitions(); // step into transitions

        runDomain(RuleDomainEnum.RESOLUTION, state, ctx);
        runDomain(RuleDomainEnum.MUTATION, state, ctx);
    }



    /** Runs eligible rules in this domain in registration order. */
    private void runDomain(RuleDomainEnum domain, GameState state, RuleContext ctx) {
        for (BaseRule r : rulesByDomain.get(domain)) {
            if (r.isEligible(state, ctx)) {
                r.apply(state, ctx);
            }
        }
    }
}




