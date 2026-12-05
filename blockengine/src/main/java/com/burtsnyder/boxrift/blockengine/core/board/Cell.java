package com.burtsnyder.boxrift.blockengine.core.board;

import com.burtsnyder.boxrift.blockengine.core.block.Block;

/** A grid location holding at most one block. */
public class Cell {
    private Block block;

    /** Creates an empty cell. */
    public Cell() {
        this.block = null;
    }

    /** Returns the block, or {@code null} when the cell is empty. */
    public Block getBlock() {
        return block;
    }

    /** Replaces the block; {@code null} empties the cell. */
    public void setBlock(Block block) {
        this.block = block;
    }

}
