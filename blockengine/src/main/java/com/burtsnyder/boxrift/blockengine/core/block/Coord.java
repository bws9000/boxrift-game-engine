package com.burtsnyder.boxrift.blockengine.core.block;

/**
 * A pair of integer coordinates, used for both grid and piece-local positions.
 * @param x column
 * @param y row
 */
public record Coord(int x, int y) {

    /** Returns the column, an alias for {@link #x()}. */
    public int col() {
        return x;
    }

    /** Returns the row, an alias for {@link #y()}. */
    public int row() {
        return y;
    }

    /** Returns a new coordinate translated by the given offsets. */
    public Coord add(int dx, int dy) {
        return new Coord(x + dx, y + dy);
    }
}


