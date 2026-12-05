package com.burtsnyder.boxrift.javafx.block;

import com.burtsnyder.boxrift.blockengine.core.actor.Boxriftle;
import com.burtsnyder.boxrift.blockengine.core.block.Block;
import javafx.scene.Group;

/** Builds a JavaFX group representing a piece at its grid origin. */
public class BoxriftleRenderer {

    /** Creates rectangles for the piece's blocks; {@code gridRows} is currently unused. */
    public static Group render(Boxriftle piece, int blockSize, int gridRows) {
        Group group = new Group();
        var o = piece.getOrigin();

        for (Block block : piece.getBlocks()) {
            int gx = o.x() + block.position().x();
            int gy = o.y() + block.position().y();


            //reversed compared to libgdx
            group.getChildren().add(
                    BlockRenderer.renderAt(block, blockSize, gx, gy)
            );

        }
        return group;
    }
}

