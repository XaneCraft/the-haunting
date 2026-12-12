
package com.xanecraft.thehaunting;

import java.util.List;

import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(
        modid = TheHaunting.MOD_ID,
        value = Dist.CLIENT
)
public class BleakBiomeColors {

    private static final BlockTintSource BLEAK_GRASS =
            new BlockTintSource() {
        @Override
        public int color(BlockState state) {
            return 0xFFFFFFFF;
        }

        @Override
        public int colorInWorld(
                BlockState state,
                BlockAndTintGetter level,
                BlockPos pos
        ) {
            int original = level.getBlockTint(
                    pos,
                    BiomeColors.GRASS_COLOR_RESOLVER
            );
            return muteColor(original, 0.55F, 0.84F);
        }

        @Override
        public int colorAsTerrainParticle(
                BlockState state,
                BlockAndTintGetter level,
                BlockPos pos
        ) {
            return colorInWorld(state, level, pos);
        }
    };

    private static final BlockTintSource BLEAK_FOLIAGE =
            new BlockTintSource() {
        @Override
        public int color(BlockState state) {
            return 0xFFFFFFFF;
        }

        @Override
        public int colorInWorld(
                BlockState state,
                BlockAndTintGetter level,
                BlockPos pos
        ) {
            int original = level.getBlockTint(
                    pos,
                    BiomeColors.FOLIAGE_COLOR_RESOLVER
            );
            return muteColor(original, 0.48F, 0.82F);
        }

        @Override
        public int colorAsTerrainParticle(
                BlockState state,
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

        // Vanilla grass and plants
        event.register(
                List.of(BLEAK_GRASS),
                Blocks.GRASS_BLOCK,
                Blocks.SHORT_GRASS,
                Blocks.TALL_GRASS,
                Blocks.FERN,
                Blocks.LARGE_FERN,
                Blocks.SUGAR_CANE
        );

        // Vanilla leaves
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

        // Biomes O' Plenty leaves
        registerBopBlocks(event, BLEAK_FOLIAGE,
                "flowering_oak_leaves",
                "cypress_leaves",
                "snowblossom_leaves",
                "origin_oak_leaves",
                "fir_leaves",
                "pine_leaves",
                "red_maple_leaves",
                "orange_maple_leaves",
                "yellow_maple_leaves",
                "redwood_leaves",
                "mahogany_leaves",
                "jacaranda_leaves",
                "palm_leaves",
                "willow_leaves",
                "dead_leaves",
                "magic_leaves",
                "umbran_leaves",
                "hellbark_leaves",
                "empyreal_leaves",
                "null_leaves",
                "bramble_leaves"
        );

        // Biomes O' Plenty grass and tinted plants
        registerBopBlocks(event, BLEAK_GRASS,
                "origin_grass_block",
                "high_grass",
                "high_grass_plant",
                "sprout",
                "clover",
                "dune_grass",
                "desert_grass",
                "dead_grass",
                "tundra_shrub",
                "enderphyte",
                "lumaloop",
                "lumaloop_plant",
                "sea_oats",
                "cattail",
                "reed",
                "watergrass"
        );

        System.out.println(
                "[The Haunting] Bleak vanilla and Biomes O' Plenty colors registered."
        );
    }

    private static void registerBopBlocks(
            RegisterColorHandlersEvent.BlockTintSources event,
            BlockTintSource tintSource,
            String... blockNames
    ) {
        for (String blockName : blockNames) {
            Identifier id = Identifier.parse(
                    "biomesoplenty:" + blockName
            );

            Block block = BuiltInRegistries.BLOCK.getValue(id);

            if (block != null && block != Blocks.AIR) {
                event.register(List.of(tintSource), block);
            }
        }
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

        red = Math.max(0, Math.min(255, red));
        green = Math.max(0, Math.min(255, green));
        blue = Math.max(0, Math.min(255, blue));

        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }
}
