
package com.xanecraft.thehaunting;

import java.util.List;

import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.BiomeColors;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(
        modid = TheHaunting.MOD_ID,
        value = Dist.CLIENT,
        bus = EventBusSubscriber.Bus.MOD
)
public class BleakBiomeColors {

    private static final BlockTintSource BLEAK_GRASS =
            new BlockTintSource() {

        @Override
        public int color(net.minecraft.world.level.block.state.BlockState state) {
            return 0xFFFFFFFF;
        }

        @Override
        public int colorInWorld(
                net.minecraft.world.level.block.state.BlockState state,
                BlockAndTintGetter level,
                BlockPos pos
        ) {
            return muteColor(
                    level.getBlockTint(pos, BiomeColors.GRASS_COLOR),
                    0.55F,
                    0.84F
            );
        }

        @Override
        public int colorAsTerrainParticle(
                net.minecraft.world.level.block.state.BlockState state,
                BlockAndTintGetter level,
                BlockPos pos
        ) {
            return colorInWorld(state, level, pos);
        }
    };

    private static final BlockTintSource BLEAK_FOLIAGE =
            new BlockTintSource() {

        @Override
        public int color(net.minecraft.world.level.block.state.BlockState state) {
            return 0xFFFFFFFF;
        }

        @Override
        public int colorInWorld(
                net.minecraft.world.level.block.state.BlockState state,
                BlockAndTintGetter level,
                BlockPos pos
        ) {
            return muteColor(
                    level.getBlockTint(pos, BiomeColors.FOLIAGE_COLOR),
                    0.48F,
                    0.82F
            );
        }

        @Override
        public int colorAsTerrainParticle(
                net.minecraft.world.level.block.state.BlockState state,
                BlockAndTintGetter level,
                BlockPos pos
        ) {
            return colorInWorld(state, level, pos);
        }
    };

    @SubscribeEvent
    public static void registerBlockTints(
            RegisterColorHandlersEvent.BlockTintSources event
    ) {

        event.register(
                List.of(BLEAK_GRASS),
                Blocks.GRASS_BLOCK,
                Blocks.SHORT_GRASS,
                Blocks.TALL_GRASS,
                Blocks.FERN,
                Blocks.LARGE_FERN,
                Blocks.SUGAR_CANE
        );

        event.register(
                List.of(BLEAK_FOLIAGE),
                Blocks.OAK_LEAVES,
                Blocks.SPRUCE_LEAVES,
                Blocks.BIRCH_LEAVES,
                Blocks.JUNGLE_LEAVES,
                Blocks.ACACIA_LEAVES,
                Blocks.DARK_OAK_LEAVES,
                Blocks.MANGROVE_LEAVES,
                Blocks.CHERRY_LEAVES,
                Blocks.AZALEA_LEAVES,
                Blocks.FLOWERING_AZALEA_LEAVES,
                Blocks.PALE_OAK_LEAVES
        );

        System.out.println("[The Haunting] Bleak biome colors registered.");
    }

    private static int muteColor(
            int original,
            float saturation,
            float brightness
    ) {
        int red = (original >> 16) & 255;
        int green = (original >> 8) & 255;
        int blue = original & 255;
        int alpha = (original >>> 24) & 255;

        float gray = (red + green + blue) / 3.0F;

        red = (int) ((gray + (red - gray) * saturation) * brightness);
        green = (int) ((gray + (green - gray) * saturation) * brightness);
        blue = (int) ((gray + (blue - gray) * saturation) * brightness);

        red = Math.min(255, Math.max(0, red));
        green = Math.min(255, Math.max(0, green));
        blue = Math.min(255, Math.max(0, blue));

        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }
}

