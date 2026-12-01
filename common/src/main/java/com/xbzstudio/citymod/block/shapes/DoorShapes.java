package com.xbzstudio.citymod.block.shapes;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.EnumMap;
import java.util.Map;

public class DoorShapes {
    public static Map<Direction, VoxelShape> createShape(
            VoxelShape south, VoxelShape north, VoxelShape east, VoxelShape west) {
        Map<Direction, VoxelShape> shapes = new EnumMap<>(Direction.class);
        shapes.put(Direction.SOUTH, south);
        shapes.put(Direction.NORTH, north);
        shapes.put(Direction.EAST, east);
        shapes.put(Direction.WEST, west);
        return shapes;
    }

    private static VoxelShape box(double x1, double y1, double z1, double x2, double y2, double z2) {
        return Block.box(x1, y1, z1, x2, y2, z2);
    }
    public static final Map<Direction, VoxelShape> CLASSROOM_DOOR_OPEN_L = createShape(
            box(0, 0, 7.5, 1, 32, 23.5),
			box(15, 0, -7.5, 16, 32, 8.5),
			box(7.5, 0, 15, 23.5, 32, 16),
			box(-7.5, 0, 0, 8.5, 32, 1)

    );
    public static final Map<Direction, VoxelShape> CLASSROOM_DOOR_OPEN_R = createShape(
            box(15, 0, 7.5, 16, 32, 23.5),
			box(0, 0, -7.5, 1, 32, 8.5),
			box(7.5, 0, 0, 23.5, 32, 1),
			box(-7.5, 0, 15, 8.5, 32, 16)
    );
    public static final Map<Direction, VoxelShape> CLASSROOM_DOOR = createShape(
             box(0, 0, 7.5, 16, 32, 8.5),
             box(0, 0, 7.5, 16, 32, 8.5),
             box(7.5, 0, 0, 8.5, 32, 16),
             box(7.5, 0, 0, 8.5, 32, 16)
    );
    public static final Map<Direction, VoxelShape> HD_DOOR_OPEN_L = createShape(
            box(0, -16, 7.5, 1, 32, 23.5),
            box(15, -16, -7.5, 16, 32, 8.5),
            box(7.5, -16, 15, 23.5, 32, 16),
            box(-7.5, -16, 0, 8.5, 32, 1)

    );
    public static final Map<Direction, VoxelShape> HD_DOOR_OPEN_R = createShape(
            box(15, -16, 7.5, 16, 32, 23.5),
            box(0, -16, -7.5, 1, 32, 8.5),
            box(7.5, -16, 0, 23.5, 32, 1),
            box(-7.5, -16, 15, 8.5, 32, 16)
    );
    public static final Map<Direction, VoxelShape> HD_DOOR = createShape(
            box(0, -16, 7.5, 16, 32, 8.5),
            box(0, -16, 7.5, 16, 32, 8.5),
            box(7.5, -16, 0, 8.5, 32, 16),
            box(7.5, -16, 0, 8.5, 32, 16)
    );
}
