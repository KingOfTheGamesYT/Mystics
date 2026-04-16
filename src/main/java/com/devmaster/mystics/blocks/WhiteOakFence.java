package com.devmaster.mystics.blocks;


import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.SoundType;

public class WhiteOakFence extends FenceBlock {

    public WhiteOakFence() {
        super(Properties.copy(Blocks.OAK_FENCE)
                .strength(2.0F, 3.0F)
                .sound(SoundType.WOOD));

    }

}