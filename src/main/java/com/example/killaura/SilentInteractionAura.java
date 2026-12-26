package com.example.killaura;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;

public class SilentInteractionAura {
    private static final double RANGE = 4.0;
    private static int tickCooldown = 0;

    public static void tick(MinecraftClient client) {
        if (client.player == null || client.world == null || client.interactionManager == null) {
            return;
        }

        if (tickCooldown > 0) {
            tickCooldown--;
            return;
        }

        Entity target = findTarget(client);
        if (target != null) {
            client.interactionManager.attackEntity(client.player, target);
            client.player.swingHand(Hand.MAIN_HAND);
            tickCooldown = 10;
        }
    }

    private static Entity findTarget(MinecraftClient client) {
        PlayerEntity player = client.player;
        if (player == null || client.world == null) return null;

        Entity closest = null;
        double closestDist = RANGE;

        for (Entity entity : client.world.getEntities()) {
            if (entity == player || !(entity instanceof LivingEntity living)) continue;
            if (!living.isAlive()) continue;

            double dist = player.distanceTo(entity);
            if (dist <= closestDist) {
                closestDist = dist;
                closest = entity;
            }
        }
        return closest;
    }
}
