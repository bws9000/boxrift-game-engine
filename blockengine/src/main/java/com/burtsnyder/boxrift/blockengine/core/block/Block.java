package com.burtsnyder.boxrift.blockengine.core.block;

/** Immutable block data; its position is local to a piece when used by an actor. */
public record Block(
        Coord position,
        BlockSetType type,
        BlockSetColor color,
        BlockMetadata metadata
){

    /** Creates a block with its type's default color and initial metadata. */
    public Block(Coord position, BlockSetType type) {
        this(position, type, BlockStyle.getColorForType(type), new BlockMetadata());
    }

    /** Creates a block with an explicit color and initial metadata. */
    public Block(Coord position, BlockSetType type, BlockSetColor color) {
        this(position, type, color, new BlockMetadata());
    }

    /** Returns the block metadata; equivalent to the record accessor. */
    public BlockMetadata getMetadata() {
        return metadata;
    }

    /** Returns a copy using the supplied metadata. */
    public Block withMetadata(BlockMetadata metadata) {
        return new Block(position, type, color, metadata);
    }

}
