package com.burtsnyder.boxrift.libgdxcore.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.burtsnyder.boxrift.blockengine.core.input.InputAction;
import com.burtsnyder.boxrift.blockengine.core.input.InputBus;
import com.burtsnyder.boxrift.blockengine.core.input.InputSignal;

/** Maps LibGDX arrow-key events to press and release signals on an input bus. */
public final class LibGDXKeyboardAdapter extends InputAdapter {
    private final InputBus inputBus;

    /** Creates an adapter that sends signals to the supplied bus. */
    public LibGDXKeyboardAdapter(InputBus inputBus) {
        this.inputBus = inputBus;
    }

    /** Installs a new adapter as LibGDX's input processor. */
    public static void attach(InputBus inputBus) {
        Gdx.input.setInputProcessor(new LibGDXKeyboardAdapter(inputBus));
    }

    /** Emits a press signal for a mapped key and returns whether it was handled. */
    @Override
    public boolean keyDown(int keycode) {
        InputAction action = mapKey(keycode);
        if (action != null) {
            inputBus.emit(InputSignal.press(action));
            return true;
        }
        return false;
    }

    /** Emits a release signal for a mapped key and returns whether it was handled. */
    @Override
    public boolean keyUp(int keycode) {
        InputAction action = mapKey(keycode);
        if (action != null) {
            inputBus.emit(InputSignal.release(action));
            return true;
        }
        return false;
    }

    /** Maps supported arrow keys to engine actions, or returns {@code null}. */
    private InputAction mapKey(int keycode) {
        return switch (keycode) {
            case Input.Keys.LEFT  -> InputAction.MOVE_LEFT;
            case Input.Keys.RIGHT -> InputAction.MOVE_RIGHT;
            case Input.Keys.DOWN  -> InputAction.SOFT_DOWN;
            case Input.Keys.UP    -> InputAction.MOVE_UP;
            default -> null;
        };
    }
}




