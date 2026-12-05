package com.burtsnyder.boxrift.blockengine.core.rules.transitions;

import com.burtsnyder.boxrift.blockengine.core.actor.Boxriftle;
import com.burtsnyder.boxrift.blockengine.core.engine.state.gates.TransitionKey;
import com.burtsnyder.boxrift.blockengine.core.types.Rotation;
import com.burtsnyder.boxrift.blockengine.core.block.Coord;

/** Identifies the lock transition associated with a piece ID. */
public record LockKey(long pieceId) implements TransitionKey {

    /** Creates a lock key from the piece's ID. */
    public static LockKey from(Boxriftle piece) {
        return new LockKey(piece.getId());
    }
}




