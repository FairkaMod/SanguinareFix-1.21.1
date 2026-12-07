package com.fairka.sanguinarefix.mixin;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "net.neoforged.neoforge.fluids.FluidUtil", remap = false)
public class ClientCrashFixMixin {
    @Redirect(
        method = "interactWithFluidHandler(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;Lnet/neoforged/neoforge/fluids/capability/IFluidHandler;)Z",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Player;getCapability(Lnet/neoforged/neoforge/capabilities/EntityCapability;)Ljava/lang/Object;"
        ),
        remap = false
    )
    private static Object providePlayerInvWrapper(Player player, Object capability) {
        try {
            Class<?> wrapperClass = Class.forName("net.neoforged.neoforge.items.wrapper.PlayerInvWrapper");
            return wrapperClass.getConstructor(Inventory.class).newInstance(player.getInventory());
        } catch (Throwable t) {
            return null;
        }
    }
}
