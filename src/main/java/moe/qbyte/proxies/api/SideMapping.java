package moe.qbyte.proxies.api;

import net.minecraft.core.Direction;

import org.jspecify.annotations.Nullable;

public enum SideMapping {
    REGULAR,
    SIDED,
    NULLSIDED,
    JUNCTION,
    SIDED_JUNCTION;

    public MappedSide getMapping(@Nullable Direction facing, @Nullable Direction accessedSide, @Nullable Direction actualSide){
        switch (this){
            case SIDED:
                return new MappedSide(facing, accessedSide, accessedSide);
            case NULLSIDED:
                return new MappedSide(facing, null, 0);
            case JUNCTION:
                // a junction forwards a sided access straight to the opposite
                // side; a sideless (null) query has no direction to forward
                // through, so it resolves to nothing rather than dereferencing null
                if (actualSide == null)
                    return MappedSide.none();
                return new MappedSide(actualSide.getOpposite(), actualSide, actualSide);
            case SIDED_JUNCTION:
                if (actualSide == null)
                    return MappedSide.none();
                return new MappedSide(actualSide.getOpposite(), accessedSide, accessedSide, actualSide);
            case REGULAR:
            default:
                // regular proxies always carry FACING, but guard anyway so a
                // sideless query can never NPE here either
                if (facing == null)
                    return MappedSide.none();
                return new MappedSide(facing, facing.getOpposite(), 0);
        }
    }

    public static class MappedSide {
        private final Direction traversalDirection;
        private final Direction accessDirection;
        private final int cachingKey;

        /**
         * A mapping that resolves to no target (null traversal). Its caching key
         * is -1, which {@link #directionsToNumber} can never return (ordinals are
         * non-negative), so the cached empty pointer never collides with a real
         * sided mapping - in particular a junction's key 0 for the DOWN face.
         */
        public static MappedSide none() {
            return new MappedSide(null, null, -1);
        }

        public MappedSide(Direction traversalDirection, Direction accessDirection, int cachingKey) {
            this.traversalDirection = traversalDirection;
            this.accessDirection = accessDirection;
            this.cachingKey = cachingKey;
        }

        public MappedSide(Direction traversalDirection, Direction accessDirection, Direction... cachingDirections) {
            this(traversalDirection, accessDirection, directionsToNumber(cachingDirections));
        }

        public Direction getTraversalDirection() {
            return traversalDirection;
        }

        public Direction getAccessDirection() {
            return accessDirection;
        }

        public int getCachingKey() {
            return this.cachingKey;
        }

        public static int directionsToNumber(Direction... directions){
            int ret = 0;

            for(Direction dir : directions){
                ret += dir!=null?dir.ordinal():6;
                ret <<= 3;
            }
            ret >>= 3;
            return ret;
        }
    }
}
