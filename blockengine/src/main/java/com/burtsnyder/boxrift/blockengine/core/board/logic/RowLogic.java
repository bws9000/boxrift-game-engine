package com.burtsnyder.boxrift.blockengine.core.board.logic;

import com.burtsnyder.boxrift.blockengine.core.board.Grid;

/** Utilities for identifying and marking rows awaiting a clear transition. */
public final class RowLogic {

    private RowLogic() {}

    /** Returns whether every cell in the given row is occupied. */
    public static boolean isFullRow(Grid grid, int y) {
        for (int x = 0; x < grid.getWidth(); x++) {
            if (grid.isEmpty(x, y)) return false;
        }
        return true;
    }

    /** Returns whether every cell contains a block marked pending clear. */
    public static boolean rowAlreadyPending(Grid grid, int y) {
        for (int x = 0; x < grid.getWidth(); x++) {
            var block = grid.peek(x, y);
            if (block == null || !block.getMetadata().pendingClear()) {
                return false;
            }
        }
        return true;
    }

    /** Replaces each block in a row with a copy marked pending clear. */
    public static void markRowPending(Grid grid, int y) {
        for (int x = 0; x < grid.getWidth(); x++) {
            var block = grid.peek(x, y);
            if (block != null) {
                grid.placeBlock(
                        x, y,
                        block.withMetadata(
                                block.getMetadata().markPendingClear()
                        )
                );
            }
        }
    }

    /** Clears pending-clear metadata from all marked blocks on the grid. */
    public static void clearPendingFlags(Grid grid) {
        for (int y = 0; y < grid.getHeight(); y++) {
            for (int x = 0; x < grid.getWidth(); x++) {
                var block = grid.peek(x, y);
                if (block != null && block.getMetadata().isPendingClear()) {
                    grid.placeBlock(
                            x, y,
                            block.withMetadata(block.getMetadata().clearPending())
                    );
                }
            }
        }
    }

}

