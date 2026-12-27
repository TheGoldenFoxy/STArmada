
package net.mcreator.starmada.procedures;

import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;

import net.mcreator.starmada_custom.items.cores.CoreItem;

@EventBusSubscriber(value = Dist.CLIENT)
public class CoreItemTooltipDisplayProcedure {

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {

        // Only apply to CoreItem and its subclasses
        if (!(event.getItemStack().getItem() instanceof CoreItem core))
            return;

        if (Screen.hasShiftDown()) {

            event.getToolTip().add(Component.empty());

            event.getToolTip().add(
                Component.literal("Generation Per Second: ")
                    .withStyle(ChatFormatting.GRAY)
                    .append(Component.literal(String.valueOf(core.getCoreGeneration()))
                    .withStyle(ChatFormatting.AQUA))
            );

            event.getToolTip().add(
                Component.literal("Maximum Energy: ")
                    .withStyle(ChatFormatting.GRAY)
                    .append(Component.literal(String.valueOf(core.getCoreMaxEnergy()))
                    .withStyle(ChatFormatting.AQUA))
            );

            event.getToolTip().add(
                Component.literal("Colour: ")
                    .withStyle(ChatFormatting.GRAY)
                    .append(Component.literal(String.format("#%06X", core.getCoreColour() & 0xFFFFFF))
                    .withStyle(ChatFormatting.AQUA))
            );

        } else {

            event.getToolTip().add(
                Component.literal("Hold [Shift] for more info")
                    .withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC)
            );

        }
    }
}
