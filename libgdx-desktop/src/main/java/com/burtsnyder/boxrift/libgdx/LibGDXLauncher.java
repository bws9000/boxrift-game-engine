package com.burtsnyder.boxrift.libgdx;

import com.burtsnyder.boxrift.blockengine.platform.interfaces.GameLauncher;

/** Adapts the desktop LibGDX launcher to the engine launcher interface. */
public class LibGDXLauncher implements GameLauncher {

    @Override
    public void launch() {
        DesktopLauncher.launch();
    }
}

