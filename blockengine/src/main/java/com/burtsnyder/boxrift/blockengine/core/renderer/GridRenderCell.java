package com.burtsnyder.boxrift.blockengine.core.renderer;

import com.burtsnyder.boxrift.blockengine.core.block.Coord;

/** Grid coordinate and pixel-space rectangle used by platform renderers. */
public record GridRenderCell(
        Coord coord,
        int pixelX,
        int pixelY,
        int width,
        int height) {
}

