package com.fairka.sanguinarefix.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.lang.reflect.Method;

@Pseudo
@Mixin(targets = "net.neoforged.neoforge.fluids.FluidUtil", remap = false)
public class ClientCrashFixMixin {
    @Inject(
        method = "interactWithFluidHandler(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;Lnet/neoforged/neoforge/fluids/capability/IFluidHandler;)Z",
        at = @At("HEAD"),
        cancellable = true,
        remap = false
    )
    private static void fixInteractWithFluidHandler(Player player, InteractionHand hand, @Coerce Object fluidHandler, CallbackInfoReturnable<Boolean> cir) {
        if (player == null || hand == null || fluidHandler == null) {
            cir.setReturnValue(false);
            return;
        }
        ItemStack held = player.getItemInHand(hand);
        if (held.isEmpty()) {
            cir.setReturnValue(false);
            return;
        }
        try {
            ClassLoader loader = player.getClass().getClassLoader();
            Class<?> wrapperClass = Class.forName("net.neoforged.neoforge.items.wrapper.PlayerInvWrapper", true, loader);
            Object invWrapper = wrapperClass.getConstructor(Inventory.class).newInstance(player.getInventory());

            Class<?> fluidUtilClass = Class.forName("net.neoforged.neoforge.fluids.FluidUtil", true, loader);
            Class<?> itemHandlerClass = Class.forName("net.neoforged.neoforge.items.IItemHandler", true, loader);
            Class<?> fluidHandlerClass = Class.forName("net.neoforged.neoforge.fluids.capability.IFluidHandler", true, loader);
            Class<?> resultClass = Class.forName("net.neoforged.neoforge.fluids.FluidActionResult", true, loader);

            Method tryFill = fluidUtilClass.getMethod(
                "tryFillContainerAndStow",
                ItemStack.class, fluidHandlerClass, itemHandlerClass, int.class, Player.class, boolean.class
            );
            Method tryEmpty = fluidUtilClass.getMethod(
                "tryEmptyContainerAndStow",
                ItemStack.class, fluidHandlerClass, itemHandlerClass, int.class, Player.class, boolean.class
            );
            Method isSuccess = resultClass.getMethod("isSuccess");
            Method getResult = resultClass.getMethod("getResult");

            Object actionResult = tryFill.invoke(null, held, fluidHandler, invWrapper, Integer.MAX_VALUE, player, true);
            if (!(boolean) isSuccess.invoke(actionResult)) {
                actionResult = tryEmpty.invoke(null, held, fluidHandler, invWrapper, Integer.MAX_VALUE, player, true);
            }

            if ((boolean) isSuccess.invoke(actionResult)) {
                player.setItemInHand(hand, (ItemStack) getResult.invoke(actionResult));
                cir.setReturnValue(true);
            } else {
                cir.setReturnValue(false);
            }
        } catch (Throwable t) {
            t.printStackTrace();
            cir.setReturnValue(false);
        }
    }
}
