package com.burtsnyder.boxrift.javafx;

import com.burtsnyder.boxrift.blockengine.platform.interfaces.GameRenderer;
import com.burtsnyder.boxrift.blockengine.core.engine.GameState;
import com.burtsnyder.boxrift.javafx.block.BoxriftleRenderer;
import javafx.scene.Group;

/** Rebuilds the JavaFX layer displaying the active piece. */
public record JavaFXBoxriftleRenderer(Group pieceLayer, int blockSize) implements GameRenderer {

    /** Creates a renderer with a null layer and zero block size. */
    public JavaFXBoxriftleRenderer() {
        this(null, 0);
    }

    /** Clears the piece layer and draws the current piece, if present. */
    @Override
    public void render(GameState state) {
        pieceLayer.getChildren().clear();
        var piece = state.getActivePiece();
        if (piece != null) {
            pieceLayer.getChildren().add(
                    BoxriftleRenderer.render(
                            piece,
                            blockSize,
                            state.getGrid().getHeight()
                    )


            );
        }
    }
}
