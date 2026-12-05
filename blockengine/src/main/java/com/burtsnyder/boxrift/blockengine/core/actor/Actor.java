package com.burtsnyder.boxrift.blockengine.core.actor;

import com.burtsnyder.boxrift.blockengine.core.block.Block;
import com.burtsnyder.boxrift.blockengine.core.block.Coord;

import java.util.List;

/** Base for a positioned collection of blocks with piece and group identifiers. */
public abstract class Actor {
    protected Coord origin;
    protected List<Block> blocks;

    protected long id;
    protected Long groupId = null;

    /** Sets this actor's identifier. */
    public void setId(long id) {
        this.id = id;
    }
    /** Returns this actor's identifier. */
    public long getId() { return this.id;}

    /** Sets the optional group identifier. */
    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    /** Creates an actor at an origin with blocks in local coordinates. */
    public Actor(Coord origin, List<Block> blocks) {
        this.origin = origin;
        this.blocks = blocks;
    }

    /** Creates an actor without initializing its origin or blocks. */
    public Actor() {}

    /** Returns the actor's local-coordinate blocks. */
    public List<Block> getBlocks() {
        return blocks;
    }

    /** Returns the actor's origin in grid coordinates. */
    public Coord getOrigin() {
        return origin;
    }

    /** Returns an actor translated by the given grid offsets. */
    public abstract Actor move(int dx, int dy);
}
