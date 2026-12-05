package com.burtsnyder.boxrift.blockengine.core.actor;

import com.burtsnyder.boxrift.blockengine.core.block.Block;
import com.burtsnyder.boxrift.blockengine.core.block.BlockSetType;
import com.burtsnyder.boxrift.blockengine.core.types.Rotation;
import com.burtsnyder.boxrift.blockengine.core.block.Coord;

import java.util.List;

/** A falling piece: a shape, its local blocks, origin, and rotation value. */
public class Boxriftle extends Actor {
    private final BlockSetType type;
    private final Rotation rotation;

    /** Compares origin, stored rotation, and type, without comparing identifiers or blocks. */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Boxriftle other)) return false;

        return origin.equals(other.origin)
                && rotation == other.rotation
                && type == other.type;
    }

    /** Computes a hash from the same fields used by equality. */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(origin, rotation, type);
    }


    /** Creates a piece from its shape, local blocks, grid origin, and rotation value. */
    public Boxriftle(BlockSetType type,
                     List<Block> blocks,
                     Coord origin,
                     Rotation rotation) {
        super(origin, blocks);
        this.type = type;
        this.rotation = rotation;
    }

    /** Returns the shape type. */
    public BlockSetType getType() { return type; }
    /** Returns the stored rotation value, which may be {@code null}. */
    public Rotation getRotation() { return rotation; }

    /** Returns a translated piece, preserving the identifiers and block list. */
    @Override
    public Boxriftle move(int dx, int dy) {
        Coord newOrigin = origin.add(dx, dy);
        Boxriftle moved = new Boxriftle(type, blocks, newOrigin, rotation);
        moved.setId(this.id);
        moved.setGroupId(this.groupId);
        return moved;
    }

    /**
     * Returns a piece whose local block positions are transformed from
     * {@code (x, y)} to {@code (y, -x)}. The stored rotation value is unchanged.
     */
    public Boxriftle rotateClockwise() {
        List<Block> rotatedBlocks = blocks.stream()
                .map(b -> {
                    Coord p = b.position();
                    Coord rotated = new Coord(p.y(), -p.x());

                    return new Block(
                            rotated,
                            b.type(),
                            b.color(),
                            b.getMetadata()
                    );
                })
                .toList();

        Boxriftle rotatedPiece = new Boxriftle(
                type,
                rotatedBlocks,
                origin,
                rotation
        );

        rotatedPiece.setId(this.id);
        rotatedPiece.setGroupId(this.groupId);

        return rotatedPiece;
    }

}
