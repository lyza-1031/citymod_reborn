package com.xbzstudio.citymod.block.genericblocks;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;
import java.util.Map;

public class GenericDoorBlock extends Block {
    public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty POWERD = BooleanProperty.create("powerd");
    public static final EnumProperty<DoorHingeSide> HINGE = BlockStateProperties.DOOR_HINGE;

    private final Map<Direction, VoxelShape> closedShapesLeft;
    private final Map<Direction, VoxelShape> closedShapesRight;
    private final Map<Direction, VoxelShape> leftOpenShapes;
    private final Map<Direction, VoxelShape> rightOpenShapes;
    private final String tooltipKey;

    public GenericDoorBlock(Map<Direction, VoxelShape> closedShapes,
                            Map<Direction, VoxelShape> leftOpenShapes,
                            Map<Direction, VoxelShape> rightOpenShapes) {
        this(closedShapes, closedShapes, leftOpenShapes, rightOpenShapes, null);
    }

    public GenericDoorBlock(Map<Direction, VoxelShape> closedShapes,
                            Map<Direction, VoxelShape> leftOpenShapes,
                            Map<Direction, VoxelShape> rightOpenShapes,
                            String tooltipKey) {
        this(closedShapes, closedShapes, leftOpenShapes, rightOpenShapes, tooltipKey);
    }
    public GenericDoorBlock(Map<Direction, VoxelShape> closedShapesLeft,
                            Map<Direction, VoxelShape> closedShapesRight,
                            Map<Direction, VoxelShape> leftOpenShapes,
                            Map<Direction, VoxelShape> rightOpenShapes) {
        this(closedShapesLeft, closedShapesRight, leftOpenShapes, rightOpenShapes, null);
    }
    public GenericDoorBlock(Map<Direction, VoxelShape> closedShapesLeft,
                            Map<Direction, VoxelShape> closedShapesRight,
                            Map<Direction, VoxelShape> leftOpenShapes,
                            Map<Direction, VoxelShape> rightOpenShapes,
                            String tooltipKey){
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .sound(SoundType.WOOD)
                .strength(3.0F)
                .noOcclusion()
                .isRedstoneConductor((bs, br, bp) -> false)
                .isSuffocating((bs, br, bp) -> false)
                .isViewBlocking((bs, br, bp) -> false));
        this.closedShapesLeft = closedShapesLeft;
        this.closedShapesRight = closedShapesRight;
        this.leftOpenShapes = leftOpenShapes;
        this.rightOpenShapes = rightOpenShapes;
        this.tooltipKey = tooltipKey;
        this.registerDefaultState(this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(HINGE, DoorHingeSide.LEFT)
                .setValue(POWERD, false));
    }

    @Override
    public void appendHoverText(ItemStack stack, BlockGetter world, List<Component> tooltip, TooltipFlag flag) {
        if (tooltipKey != null && !tooltipKey.isEmpty()) {
            tooltip.add(Component.translatable(tooltipKey).withStyle(ChatFormatting.GRAY));
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }
        if (!level.isClientSide) {
            BlockState newState = state.cycle(POWERD);
            level.setBlock(pos, newState, 10);
            level.playSound(null, pos,
                    newState.getValue(POWERD) ? SoundEvents.WOODEN_DOOR_OPEN : SoundEvents.WOODEN_DOOR_CLOSE,
                    SoundSource.BLOCKS, 1.0F, level.random.nextFloat() * 0.1F + 0.9F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        Direction direction = state.getValue(FACING);
        boolean isRightHinge = state.getValue(HINGE) == DoorHingeSide.RIGHT;
        boolean isOpen = state.getValue(POWERD);

        Map<Direction, VoxelShape> targetShapes;
        if (isOpen) {
            targetShapes = isRightHinge ? rightOpenShapes : leftOpenShapes;
        } else {
            targetShapes = isRightHinge ? closedShapesRight : closedShapesLeft;
        }
        return targetShapes.getOrDefault(direction, Shapes.empty());
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite()) // 通常门放置时需要 getOpposite
                .setValue(HINGE, getHinge(context))
                .setValue(POWERD, false);
    }

    private static DoorHingeSide getHinge(BlockPlaceContext context) {
        Direction facing = context.getHorizontalDirection();
        Direction right = facing.getClockWise();
        Vec3 click = context.getClickLocation();
        double dx = click.x - (context.getClickedPos().getX() + 0.5);
        double dz = click.z - (context.getClickedPos().getZ() + 0.5);
        return dx * right.getStepX() + dz * right.getStepZ() > 0.0
                ? DoorHingeSide.RIGHT
                : DoorHingeSide.LEFT;
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        if (mirror == Mirror.NONE) {
            return state;
        }
        return state.rotate(mirror.getRotation(state.getValue(FACING)))
                .setValue(HINGE, state.getValue(HINGE) == DoorHingeSide.LEFT
                        ? DoorHingeSide.RIGHT
                        : DoorHingeSide.LEFT);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, HINGE, POWERD);
    }
}