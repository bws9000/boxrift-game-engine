package com.burtsnyder.boxrift.blockengine.core.renderer;

import com.burtsnyder.boxrift.blockengine.core.board.Grid;
import com.burtsnyder.boxrift.blockengine.core.block.Coord;

import java.util.ArrayList;
import java.util.List;

/** Converts grid coordinates into pixel rectangles for renderers. */
public class GridRenderLogic {
    /** Generates one rectangle per grid cell using the supplied block size. */
    public static List<GridRenderCell> generate(Grid grid, int blockSize) {
        List<GridRenderCell> cells = new ArrayList<>();
        for (int y = 0; y < grid.getHeight(); y++) {
            for (int x = 0; x < grid.getWidth(); x++) {
                int px = x * blockSize;
                int py = y * blockSize;
                cells.add(new GridRenderCell(new Coord(x, y), px, py, blockSize, blockSize));
            }
        }
        return cells;
    }
}
