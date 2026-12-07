package com.fairka.sanguinarefix.mixin;

import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.effect.MobEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEffectInstance.class)
public class ExampleMixin {
    @Inject(method = "save", at = @At("HEAD"), cancellable = true)
    private void skipBrokenVampireEffect(CallbackInfoReturnable<Tag> cir) {
        MobEffectInstance self = (MobEffectInstance) (Object) this;
        if (!(self.getEffect() instanceof Holder.Reference<?>)) {
            cir.setReturnValue(new CompoundTag());
        }
    }
}
