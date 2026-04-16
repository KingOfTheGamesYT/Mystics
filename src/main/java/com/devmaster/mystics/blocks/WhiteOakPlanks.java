package com.devmaster.mystics.blocks;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;

public class WhiteOakPlanks extends Block {

    public WhiteOakPlanks() {
        super(Properties.copy(Blocks.OAK_PLANKS)
                .strength(2.0F, 3.0F)
                .sound(SoundType.WOOD));
    }
}