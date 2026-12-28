package com.xbzstudio.citymod.client;

import com.xbzstudio.citymod.entity.ModEntities;
import dev.architectury.registry.client.level.entity.EntityRendererRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public final class CityModClient {
    private static boolean treeTankColorRegistered;

    private CityModClient() {
    }

    public static void init() {
        EntityRendererRegistry.register(() -> ModEntities.SEAT, SeatRenderer::new);
    }

    /**
     * BlockColors is created after client entrypoints have run, so registration
     * has to happen on the first client tick rather than inside init().
     */
    public static void initColors() {
        if (treeTankColorRegistered) {
            return;
        }
        BlockColors blockColors = Minecraft.getInstance().getBlockColors();
        if (blockColors == null) {
            return;
        }
        Block treeTank = BuiltInRegistries.BLOCK.get(new ResourceLocation("citymod", "tree_tank"));
        if (treeTank == null || treeTank == Blocks.AIR) {
            return;
        }
        blockColors.register((state, level, pos, tintIndex) -> {
            if (tintIndex != 0) {
                return -1;
            }
            return level != null && pos != null
                    ? BiomeColors.getAverageGrassColor(level, pos)
                    : GrassColor.get(0.5D, 1.0D);
        }, treeTank);
        treeTankColorRegistered = true;
    }
}
