package com.devmaster.mystics.blocks;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;


public class WhiteOakDoor extends DoorBlock {

    public WhiteOakDoor() {
        super(Properties.copy(Blocks.OAK_DOOR)
                .strength(3.0F, 3.0F)
                .sound(SoundType.WOOD),
                BlockSetType.OAK);

    }
}