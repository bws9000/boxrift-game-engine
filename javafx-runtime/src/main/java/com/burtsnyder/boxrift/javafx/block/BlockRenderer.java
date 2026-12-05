package com.burtsnyder.boxrift.javafx.block;

import com.burtsnyder.boxrift.blockengine.core.block.Block;
import javafx.scene.shape.Rectangle;


/** Creates JavaFX rectangles for grid cells and colored blocks. */
public class BlockRenderer {

    /** Creates a rectangle at the specified grid coordinate. */
    public static Rectangle renderGridCell(
            int gridX,
            int gridY,
            int blockSize
    ) {
        Rectangle rect = new Rectangle(blockSize, blockSize);
        rect.setX(gridX * blockSize);
        rect.setY(gridY * blockSize);
        return rect;
    }


    /** Creates a rectangle at the coordinate and applies the block's color. */
    public static Rectangle renderAt(
            Block block,
            int blockSize,
            int gridX,
            int gridY
    ) {
        Rectangle rect = renderGridCell(gridX, gridY, blockSize);
        applyColor(rect, block);
        return rect;
    }


    /** Applies a block's logical color to a JavaFX rectangle. */
    private static void applyColor(Rectangle rect, Block block) {
        switch (block.color()) {
            case CYAN -> rect.setFill(javafx.scene.paint.Color.CYAN);
            case YELLOW -> rect.setFill(javafx.scene.paint.Color.YELLOW);
            case PURPLE -> rect.setFill(javafx.scene.paint.Color.PURPLE);
            case GREEN -> rect.setFill(javafx.scene.paint.Color.GREEN);
            case ORANGE -> rect.setFill(javafx.scene.paint.Color.ORANGE);
            case BLUE -> rect.setFill(javafx.scene.paint.Color.BLUE);
            case RED -> rect.setFill(javafx.scene.paint.Color.RED);
        }
    }
}

