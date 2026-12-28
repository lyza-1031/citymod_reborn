package com.xbzstudio.citymod.block.genericblocks;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;

import java.util.List;

public class GenericStairBlock extends StairBlock {
    private final String tooltipKey;

    public GenericStairBlock(BlockState baseState) {
        this(baseState, null);
    }

    public GenericStairBlock(BlockState baseState, String tooltipKey) {
        super(baseState, BlockBehaviour.Properties.of()
                .mapColor(safeMapColor(baseState))
                .sound(SoundType.STONE)
                .strength(1f, 10f)
                .noOcclusion()
                .isRedstoneConductor((bs, br, bp) -> false));
        this.tooltipKey = tooltipKey;
    }

    private static MapColor safeMapColor(BlockState baseState) {
        try {
            return baseState.getMapColor(null, null);
        } catch (RuntimeException e) {
            return MapColor.STONE;
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, BlockGetter world, List<Component> tooltip, TooltipFlag flag) {
        if (tooltipKey != null && !tooltipKey.isEmpty()) {
            tooltip.add(Component.translatable(tooltipKey).withStyle(ChatFormatting.GRAY));
        }
    }
}