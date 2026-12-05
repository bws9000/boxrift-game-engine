package com.burtsnyder.boxrift.blockengine.core.input;

/** Pairs a signal kind with a logical player action. */
public record InputSignal(InputKind kind, InputAction action) {
    /** Creates a press signal. */
    public static InputSignal press(InputAction a)   { return new InputSignal(InputKind.PRESS, a); }
    /** Creates a release signal. */
    public static InputSignal release(InputAction a) { return new InputSignal(InputKind.RELEASE, a); }
    /** Creates a one-shot signal; the current keyboard system does not emit it as a frame action. */
    public static InputSignal oneShot(InputAction a) { return new InputSignal(InputKind.ONE_SHOT, a); }
}
