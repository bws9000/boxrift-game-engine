package com.burtsnyder.boxrift.blockengine.core.rules.transitions;

import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.TransitionKey;

/** Identifies a row-clear transition by row index. */
public record RowClearKey(int row) implements TransitionKey { }

