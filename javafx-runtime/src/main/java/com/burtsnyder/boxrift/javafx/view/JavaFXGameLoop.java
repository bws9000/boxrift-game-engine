package com.burtsnyder.boxrift.javafx.view;

import com.burtsnyder.boxrift.blockengine.core.board.Grid;
import com.burtsnyder.boxrift.blockengine.core.engine.GameLoop;
import com.burtsnyder.boxrift.blockengine.core.input.InputBus;
import com.burtsnyder.boxrift.blockengine.core.input.MinimalInputBus;
import com.burtsnyder.boxrift.blockengine.core.input.keyboard.KeyboardInputSystem;
import com.burtsnyder.boxrift.javafx.JavaFXBoxriftleRenderer;
import com.burtsnyder.boxrift.javafx.JavaFXGridRenderer;
import com.burtsnyder.boxrift.javafx.block.JavaFXGridBlockRenderer;
import com.burtsnyder.boxrift.javafx.board.JavaFXGridLinesRenderer;
import com.burtsnyder.boxrift.javafx.input.JavaFXKeyboardAdapter;
import javafx.animation.AnimationTimer;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.stage.Stage;

/** JavaFX animation loop that processes input, ticks the engine, and redraws layers. */
public class JavaFXGameLoop extends GameLoop {

    private final InputBus inputBus;
    private final KeyboardInputSystem keyboard;

    private Group lockedLayer;
    private Group pieceLayer;
    private JavaFXBoxriftleRenderer pieceRenderer;


    /** Creates the loop with a default input bus and grid. */
    public JavaFXGameLoop(int blockSize, int col, int row, String gameName) {
        this(
                blockSize,
                col,
                row,
                gameName,
                new MinimalInputBus(),
                new Grid(col, row)
        );
    }

    /** Creates the loop with a supplied input bus; the base loop currently creates its own grid. */
    public JavaFXGameLoop(
            int blockSize,
            int col,
            int row,
            String gameName,
            InputBus inputBus,
            Grid grid
    ) {
        super(blockSize, col, row, inputBus, grid);
        this.inputBus = inputBus;
        this.keyboard = new KeyboardInputSystem(inputBus, 170, 40);
    }

    /** Starts an animation timer that advances and renders the game on each frame. */
    @Override
    public void start() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                var actions = keyboard.update(now);
                manager.enqueueActions(actions);
                manager.tick();

                lockedLayer.getChildren().clear();

                JavaFXGridBlockRenderer.render(
                        manager.getState(),
                        lockedLayer,
                        blockSize
                );

                pieceRenderer.render(manager.getState());
            }

        };
        timer.start();
    }


    /** Builds scene layers, installs keyboard input, and shows the stage. */
    public void attach(Stage stage, Group root) {
        lockedLayer = new Group();
        pieceLayer = new Group();
        Group gridLayer = new Group();

        root.getChildren().addAll(
                lockedLayer,
                pieceLayer,
                gridLayer
        );

        pieceRenderer = new JavaFXBoxriftleRenderer(pieceLayer, blockSize);

        JavaFXGridLinesRenderer.render(
                manager.getState().getGrid(),
                gridLayer,
                blockSize
        );

        Scene scene = new Scene(
                root,
                col * blockSize,
                row * blockSize
        );

        JavaFXKeyboardAdapter.attachDefault(scene, stage, inputBus);
        stage.setScene(scene);
        stage.show();
    }




    /** Returns the group used to draw the active piece. */
    public Group getPieceLayer() {
        return pieceLayer;
    }
}



