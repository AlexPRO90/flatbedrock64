package com.custom.flatbedrock64;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

@Mod(
    modid = "flatbedrock64",
    name = "Bober: Flat Bedrock Y-64",
    version = "@VERSION@",
    dependencies = "after:*",
    acceptableRemoteVersions = "*"
)
public class FlatBedrock64 {

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onPopulateChunk(PopulateChunkEvent.Post event) {
        World world = event.getWorld();
        if (world.isRemote) return;

        Chunk chunk = world.getChunk(event.getChunkX(), event.getChunkZ());
        int startX = event.getChunkX() << 4;
        int startZ = event.getChunkZ() << 4;
        int dim = world.provider.getDimension();

        Block deepslateBlock = ForgeRegistries.BLOCKS.getValue(new ResourceLocation("cavesandcliffsbackport", "deepslate"));
        IBlockState fillerOverworld = (deepslateBlock != null) ? deepslateBlock.getDefaultState() : Blocks.STONE.getDefaultState();
        IBlockState bedrock = Blocks.BEDROCK.getDefaultState();
        IBlockState netherrack = Blocks.NETHERRACK.getDefaultState();

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                int worldX = startX + x;
                int worldZ = startZ + z;

                if (dim == -1) {
                    for (int y = 1; y <= 4; y++) {
                        pos.setPos(worldX, y, worldZ);
                        if (chunk.getBlockState(pos).getBlock() == Blocks.BEDROCK) {
                            chunk.setBlockState(pos, netherrack);
                        }
                    }
                    for (int y = 122; y <= 126; y++) {
                        pos.setPos(worldX, y, worldZ);
                        if (chunk.getBlockState(pos).getBlock() == Blocks.BEDROCK) {
                            chunk.setBlockState(pos, netherrack);
                        }
                    }
                    pos.setPos(worldX, 0, worldZ);
                    if (chunk.getBlockState(pos).getBlock() != Blocks.BEDROCK) {
                        chunk.setBlockState(pos, bedrock);
                    }
                    pos.setPos(worldX, 127, worldZ);
                    if (chunk.getBlockState(pos).getBlock() != Blocks.BEDROCK) {
                        chunk.setBlockState(pos, bedrock);
                    }
                } else {
                    for (int y = -63; y <= -59; y++) {
                        pos.setPos(worldX, y, worldZ);
                        if (chunk.getBlockState(pos).getBlock() == Blocks.BEDROCK) {
                            chunk.setBlockState(pos, fillerOverworld);
                        }
                    }
                    pos.setPos(worldX, -64, worldZ);
                    if (chunk.getBlockState(pos).getBlock() != Blocks.BEDROCK) {
                        chunk.setBlockState(pos, bedrock);
                    }
                }
            }
        }
        chunk.markDirty();
    }
}
