package com.devmaster.mystics.blocks;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;

public class WhiteOakSlab extends SlabBlock {

    public WhiteOakSlab() {
        super(Properties.copy(Blocks.OAK_SLAB)
                .strength(2.0F, 3.0F)
                .sound(SoundType.WOOD));
    }
}