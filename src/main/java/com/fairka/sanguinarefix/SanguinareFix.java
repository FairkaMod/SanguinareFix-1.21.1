package com.fairka.sanguinarefix;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.joml.Vector3f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;

public class SanguinareFix implements ModInitializer {
    public static final String MOD_ID = "sanguinarefix";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final DustParticleOptions BLOOD_SURFACE = new DustParticleOptions(new Vector3f(0.65f, 0.02f, 0.02f), 1.15f);

    @Override
    public void onInitialize() {
        LOGGER.info("SanguinareFix initialized!");

        ServerTickEvents.END_WORLD_TICK.register(level -> {
            if (level.getGameTime() % 4 != 0) return;

            for (ServerPlayer player : level.players()) {
                BlockPos center = player.blockPosition();
                for (BlockPos pos : BlockPos.betweenClosed(center.offset(-10, -5, -10), center.offset(10, 5, 10))) {
                    BlockEntity be = level.getBlockEntity(pos);
                    if (be != null && be.getClass().getName().equals("de.teamlapen.vampirism.blockentity.AltarInspirationBlockEntity")) {
                        try {
                            Method getTank = be.getClass().getMethod("getTank");
                            Object tank = getTank.invoke(be);
                            Method getAmount = tank.getClass().getMethod("getFluidAmount");
                            int amount = (int) getAmount.invoke(tank);

                            if (amount > 0) {
                                double fillRatio = Math.min(1.0, amount / 6000.0);
                                double y = pos.getY() + 0.55 + (fillRatio * 0.33);

                                for (double dx = -0.22; dx <= 0.22; dx += 0.11) {
                                    for (double dz = -0.22; dz <= 0.22; dz += 0.11) {
                                        level.sendParticles(
                                            BLOOD_SURFACE,
                                            pos.getX() + 0.5 + dx,
                                            y,
                                            pos.getZ() + 0.5 + dz,
                                            1,
                                            0.01, 0.0, 0.01,
                                            0.0
                                        );
                                    }
                                }
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                }
            }
        });
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
