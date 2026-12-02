package com.xbzstudio.citymod.block.shapes;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.shapes.Shapes;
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
    public static final Map<Direction, VoxelShape> PUSHPULL_BLACKBOARD_A = createShape(
            Shapes.or(box(-15, 0, 14, 15, 1, 16), box(-15, 1, 14, 15, 28, 15), box(-16, 0, 14, -15, 29, 16), box(15, 0, 14, 16, 29, 16), box(-15, 28, 14, 15, 29, 16), box(1, 0, 11, 31, 1, 14), box(1, 1, 12, 31, 28, 13),
                    box(0, 0, 11, 1, 29, 14), box(31, 0, 11, 32, 29, 14), box(1, 28, 11, 31, 29, 14)),
			Shapes.or(box(1, 0, 0, 31, 1, 2), box(1, 1, 1, 31, 28, 2), box(31, 0, 0, 32, 29, 2), box(0, 0, 0, 1, 29, 2), box(1, 28, 0, 31, 29, 2), box(-15, 0, 2, 15, 1, 5), box(-15, 1, 3, 15, 28, 4), box(15, 0, 2, 16, 29, 5),
    box(-16, 0, 2, -15, 29, 5), box(-15, 28, 2, 15, 29, 5)),
			Shapes.or(box(14, 0, 1, 16, 1, 31), box(14, 1, 1, 15, 28, 31), box(14, 0, 31, 16, 29, 32), box(14, 0, 0, 16, 29, 1), box(14, 28, 1, 16, 29, 31), box(11, 0, -15, 14, 1, 15), box(12, 1, -15, 13, 28, 15),
    box(11, 0, 15, 14, 29, 16), box(11, 0, -16, 14, 29, -15), box(11, 28, -15, 14, 29, 15)),
			Shapes.or(box(0, 0, -15, 2, 1, 15), box(1, 1, -15, 2, 28, 15), box(0, 0, -16, 2, 29, -15), box(0, 0, 15, 2, 29, 16), box(0, 28, -15, 2, 29, 15), box(2, 0, 1, 5, 1, 31), box(3, 1, 1, 4, 28, 31), box(2, 0, 0, 5, 29, 1),
    box(2, 0, 31, 5, 29, 32), box(2, 28, 1, 5, 29, 31)));

    public static final Map<Direction, VoxelShape> PUSHPULL_BLACKBOARD_B = createShape(
            Shapes.or(
                    box(0, 0, 0, 1, 29, 2),
                    box(1, 0, 0, 31, 1, 2),
                    box(1, 1, 0, 31, 28, 1),
                    box(1, 28, 0, 31, 29, 2),
                    box(31, 0, 0, 32, 29, 2)),
            Shapes.or(
                    box(-15, 0, 14, 15, 1, 16),
                    box(-15, 1, 15, 15, 28, 16),
                    box(-15, 28, 14, 15, 29, 16),
                    box(-16, 0, 14, -15, 29, 16),
                    box(15, 0, 14, 16, 29, 16)),
            Shapes.or(
                    box(0, 0, -15, 2, 1, 15),
                    box(0, 0, -16, 2, 29, -15),
                    box(0, 0, 15, 2, 29, 16),
                    box(0, 1, -15, 1, 28, 15),
                    box(0, 28, -15, 2, 29, 15)),
            Shapes.or(
                    box(14, 0, 0, 16, 29, 1),
                    box(14, 0, 1, 16, 1, 31),
                    box(14, 0, 31, 16, 29, 32),
                    box(14, 28, 1, 16, 29, 31),
                    box(15, 1, 1, 16, 28, 31)));
    public static final Map<Direction, VoxelShape> PUSHPULL_BLACKBOARD_C = createShape(
            Shapes.or(box(1, 0, 14, 31, 1, 16), box(1, 1, 14, 31, 28, 15), box(0, 0, 14, 1, 29, 16), box(31, 0, 14, 32, 29, 16), box(1, 28, 14, 31, 29, 16), box(-15, 0, 11, 15, 1, 14), box(-15, 1, 12, 15, 28, 13),
                    box(-16, 0, 11, -15, 29, 14), box(15, 0, 11, 16, 29, 14), box(-15, 28, 11, 15, 29, 14)),
			    Shapes.or(box(-15, 0, 0, 15, 1, 2), box(-15, 1, 1, 15, 28, 2), box(15, 0, 0, 16, 29, 2), box(-16, 0, 0, -15, 29, 2), box(-15, 28, 0, 15, 29, 2), box(1, 0, 2, 31, 1, 5), box(1, 1, 3, 31, 28, 4), box(31, 0, 2, 32, 29, 5),
    box(0, 0, 2, 1, 29, 5), box(1, 28, 2, 31, 29, 5)),
                Shapes.or(box(14, 0, -15, 16, 1, 15), box(14, 1, -15, 15, 28, 15), box(14, 0, 15, 16, 29, 16), box(14, 0, -16, 16, 29, -15), box(14, 28, -15, 16, 29, 15), box(11, 0, 1, 14, 1, 31), box(12, 1, 1, 13, 28, 31),
    box(11, 0, 31, 14, 29, 32), box(11, 0, 0, 14, 29, 1), box(11, 28, 1, 14, 29, 31)),
			    Shapes.or(box(0, 0, 1, 2, 1, 31), box(1, 1, 1, 2, 28, 31), box(0, 0, 0, 2, 29, 1), box(0, 0, 31, 2, 29, 32), box(0, 28, 1, 2, 29, 31), box(2, 0, -15, 5, 1, 15), box(3, 1, -15, 4, 28, 15), box(2, 0, -16, 5, 29, -15),
    box(2, 0, 15, 5, 29, 16), box(2, 28, -15, 5, 29, 15)));

    public static final Map<Direction, VoxelShape> PUSHPULL_BLACKBOARD_D = createShape(
            Shapes.or(box(-15, 0, 14, 15, 1, 16), box(-15, 1, 14, 15, 28, 15), box(-16, 0, 14, -15, 29, 16), box(15, 0, 14, 16, 29, 16), box(-15, 28, 14, 15, 29, 16), box(-15, 0, 11, 15, 1, 14), box(-15, 1, 12, 15, 28, 13),
                    box(-16, 0, 11, -15, 29, 14), box(15, 0, 11, 16, 29, 14), box(-15, 28, 11, 15, 29, 14)),
			Shapes.or(box(1, 0, 0, 31, 1, 2), box(1, 1, 1, 31, 28, 2), box(31, 0, 0, 32, 29, 2), box(0, 0, 0, 1, 29, 2), box(1, 28, 0, 31, 29, 2), box(1, 0, 2, 31, 1, 5), box(1, 1, 3, 31, 28, 4), box(31, 0, 2, 32, 29, 5),
    box(0, 0, 2, 1, 29, 5), box(1, 28, 2, 31, 29, 5)),
			Shapes.or(box(14, 0, 1, 16, 1, 31), box(14, 1, 1, 15, 28, 31), box(14, 0, 31, 16, 29, 32), box(14, 0, 0, 16, 29, 1), box(14, 28, 1, 16, 29, 31), box(11, 0, 1, 14, 1, 31), box(12, 1, 1, 13, 28, 31), box(11, 0, 31, 14, 29, 32),
    box(11, 0, 0, 14, 29, 1), box(11, 28, 1, 14, 29, 31)),
			Shapes.or(box(0, 0, -15, 2, 1, 15), box(1, 1, -15, 2, 28, 15), box(0, 0, -16, 2, 29, -15), box(0, 0, 15, 2, 29, 16), box(0, 28, -15, 2, 29, 15), box(2, 0, -15, 5, 1, 15), box(3, 1, -15, 4, 28, 15), box(2, 0, -16, 5, 29, -15),
    box(2, 0, 15, 5, 29, 16), box(2, 28, -15, 5, 29, 15)));
    public static final Map<Direction, VoxelShape> PUSHPULL_BLACKBOARD_E = createShape(
            Shapes.or(box(1, 0, 14, 31, 1, 16), box(1, 1, 14, 31, 28, 15), box(0, 0, 14, 1, 29, 16), box(31, 0, 14, 32, 29, 16), box(1, 28, 14, 31, 29, 16), box(1, 0, 11, 31, 1, 14), box(1, 1, 12, 31, 28, 13), box(0, 0, 11, 1, 29, 14),
                    box(31, 0, 11, 32, 29, 14), box(1, 28, 11, 31, 29, 14)),
			      Shapes.or(box(-15, 0, 0, 15, 1, 2), box(-15, 1, 1, 15, 28, 2), box(15, 0, 0, 16, 29, 2), box(-16, 0, 0, -15, 29, 2), box(-15, 28, 0, 15, 29, 2), box(-15, 0, 2, 15, 1, 5), box(-15, 1, 3, 15, 28, 4), box(15, 0, 2, 16, 29, 5),
    box(-16, 0, 2, -15, 29, 5), box(-15, 28, 2, 15, 29, 5)),
		          Shapes.or(box(14, 0, -15, 16, 1, 15), box(14, 1, -15, 15, 28, 15), box(14, 0, 15, 16, 29, 16), box(14, 0, -16, 16, 29, -15), box(14, 28, -15, 16, 29, 15), box(11, 0, -15, 14, 1, 15), box(12, 1, -15, 13, 28, 15),
    box(11, 0, 15, 14, 29, 16), box(11, 0, -16, 14, 29, -15), box(11, 28, -15, 14, 29, 15)),
                  Shapes.or(box(0, 0, 1, 2, 1, 31), box(1, 1, 1, 2, 28, 31), box(0, 0, 0, 2, 29, 1), box(0, 0, 31, 2, 29, 32), box(0, 28, 1, 2, 29, 31), box(2, 0, 1, 5, 1, 31), box(3, 1, 1, 4, 28, 31), box(2, 0, 0, 5, 29, 1),
    box(2, 0, 31, 5, 29, 32), box(2, 28, 1, 5, 29, 31)));

};
