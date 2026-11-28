package com.gildedgames.the_aether.mixins.early.minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.entity.EntityLivingBase;

/** Whether an entity is jumping, which PlayerAether used to read by reflection every tick. */
@Mixin(EntityLivingBase.class)
public interface AccessorEntityLivingBase_Jumping {

	@Accessor("isJumping")
	boolean aether_legacy$isJumping();
}
