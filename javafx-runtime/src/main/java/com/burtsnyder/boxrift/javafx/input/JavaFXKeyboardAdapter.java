package com.burtsnyder.boxrift.javafx.input;

import com.burtsnyder.boxrift.blockengine.core.input.*;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;

import java.util.*;

/**
 * Maps JavaFX {@link KeyCode} events to engine-level {@link InputSignal}s
 * and delivers them to an {@link InputBus}
 */
public final class JavaFXKeyboardAdapter {
    private final InputBus inputBus;
    private final Map<KeyCode, InputAction> holdBindings;
    /*private final Map<KeyCode, InputAction> oneShotBindings;*/
    private final Set<KeyCode> pressed = new HashSet<>();

    /** Creates an adapter with the supplied held-key bindings. */
    public JavaFXKeyboardAdapter(InputBus inputBus,
                                 Map<KeyCode, InputAction> holdBindings) {
        this.inputBus = Objects.requireNonNull(inputBus);
        this.holdBindings = new HashMap<>(holdBindings);
/*        this.oneShotBindings = new HashMap<>(oneShotBindings);*/
    }

    /** Installs key handlers and clears the pressed-key set when focus is lost. */
    public void attach(Scene scene, Stage stage) {
        stage.focusedProperty().addListener(
                (obs, was, is) -> {
                    if (!is) pressed.clear(); });

        scene.setOnKeyPressed(e -> {
            KeyCode code = e.getCode();
            if (!pressed.add(code)){
                return;// stop os repeats
            }
            InputAction a = holdBindings.get(code);
            if (a != null) { inputBus.emit(InputSignal.press(a)); return; }
            /*a = oneShotBindings.get(code);*/
            if (a != null) { inputBus.emit(InputSignal.oneShot(a)); }
        });

        scene.setOnKeyReleased(e -> {
            KeyCode code = e.getCode();
            pressed.remove(code);
            InputAction a = holdBindings.get(code);
            if (a != null) { inputBus.emit(InputSignal.release(a)); }
        });
    }

    /** Installs the default arrow-key bindings. */
    public static void attachDefault(Scene scene, Stage stage, InputBus inputBus) {
        Map<KeyCode, InputAction> hold = Map.of(
                KeyCode.LEFT,  InputAction.MOVE_LEFT,
                KeyCode.RIGHT, InputAction.MOVE_RIGHT,
                KeyCode.DOWN,  InputAction.SOFT_DOWN,
                KeyCode.UP, InputAction.MOVE_UP
        );
/*        Map<KeyCode, InputAction> oneShot = Map.of(
                KeyCode.Z, InputAction.ROTATE_LEFT,
                KeyCode.X, InputAction.ROTATE_RIGHT
        );*/
        var adapter = new JavaFXKeyboardAdapter(inputBus, hold);
        adapter.attach(scene, stage);
    }
}
