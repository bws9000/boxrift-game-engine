package com.burtsnyder.boxrift.blockengine.core.block;

/** Immutable per-block identifiers and flags for lifecycle and rendering. */
public record BlockMetadata(
        long pieceId,
        long groupId,
        boolean locked,
        boolean justSpawned,
        boolean pendingClear,
        boolean blinking
) {
    public static final long NO_PIECE = 0;
    public static final long NO_GROUP = 0;

    /** Creates initial metadata: no IDs, not locked, and marked just spawned. */
    public BlockMetadata() {
        this(
                NO_PIECE,
                NO_GROUP,
                false,
                true,
                false,
                false
        );
    }

    /** Returns a copy marked pending clear. */
    public BlockMetadata markPendingClear() {
        return new BlockMetadata(
                pieceId, groupId, locked, justSpawned, true, blinking
        );
    }

    /** Returns a copy with the pending-clear flag removed. */
    public BlockMetadata clearPending() {
        return new BlockMetadata(
                pieceId, groupId, locked, justSpawned, false, blinking
        );
    }

    /** Returns a copy with the given blinking flag. */
    public BlockMetadata withBlink(boolean blinking) {
        return new BlockMetadata(
                pieceId,
                groupId,
                locked,
                justSpawned,
                pendingClear,
                blinking
        );
    }

    /** Returns the pending-clear flag. */
    public boolean isPendingClear() {
        return pendingClear;
    }

    /** Returns the blinking flag. */
    public boolean isBlink() {
        return blinking;
    }
}
