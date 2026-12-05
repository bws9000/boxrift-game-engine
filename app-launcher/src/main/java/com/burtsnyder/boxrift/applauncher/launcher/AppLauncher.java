package com.burtsnyder.boxrift.applauncher.launcher;

import com.burtsnyder.boxrift.blockengine.platform.interfaces.GameLauncher;
import com.burtsnyder.boxrift.javafx.JavaFXLauncher;
import com.burtsnyder.boxrift.libgdx.LibGDXLauncher;

/** Chooses a desktop frontend using the {@code platform} system property. */
public class AppLauncher {
    /** Launches LibGDX for {@code libGDX}; all other values use JavaFX. */
    public static void main(String[] args) {

        String platform = System.getProperty("platform", "javaFX");

        GameLauncher launcher = switch (platform) {
            case "libGDX" -> new LibGDXLauncher();
            default -> new JavaFXLauncher();
        };
        launcher.launch();
    }
}


