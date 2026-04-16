package com.devmaster.mystics.blocks;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;

public class WhiteOakWood extends RotatedPillarBlock {

    public WhiteOakWood() {
        super(Properties.copy(Blocks.OAK_WOOD)
                .strength(2.0F, 2.0F)
                .sound(SoundType.WOOD));
    }
}