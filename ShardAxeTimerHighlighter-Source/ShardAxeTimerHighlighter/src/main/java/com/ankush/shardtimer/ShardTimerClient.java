package com.ankush.shardtimer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Items;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ShardTimerClient implements ClientModInitializer {
    private static final Pattern TIMER_PATTERN = Pattern.compile(
            "(?i)Self\\s*Destruct:\\s*(?:(\\d+)\\s*h)?\\s*(?:(\\d+)\\s*m)?"
    );

    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register((stack, tooltipContext, tooltipType, lines) -> {
            // DonutSMP's Shard Sell Axe is shown as a netherite axe in the supplied screenshot.
            if (!stack.is(Items.NETHERITE_AXE) || lines.isEmpty()) {
                return;
            }

            boolean isShardSellAxe = lines.stream()
                    .map(Component::getString)
                    .anyMatch(line -> line.trim().equalsIgnoreCase("Shard Sell Axe"));

            if (!isShardSellAxe) {
                return;
            }

            for (int i = 0; i < lines.size(); i++) {
                String original = lines.get(i).getString();
                Matcher matcher = TIMER_PATTERN.matcher(original);
                if (!matcher.find()) {
                    continue;
                }

                int hours = matcher.group(1) == null ? 0 : Integer.parseInt(matcher.group(1));
                int minutes = matcher.group(2) == null ? 0 : Integer.parseInt(matcher.group(2));
                int totalMinutes = hours * 60 + minutes;

                ChatFormatting color = colorFor(totalMinutes);
                MutableComponent highlighted = Component.literal(original)
                        .setStyle(lines.get(i).getStyle().withColor(color));
                lines.set(i, highlighted);
            }
        });
    }

    private static ChatFormatting colorFor(int totalMinutes) {
        if (totalMinutes >= 23 * 60) return ChatFormatting.GREEN; // 23h+
        if (totalMinutes >= 20 * 60) return ChatFormatting.DARK_GREEN;
        if (totalMinutes >= 15 * 60) return ChatFormatting.AQUA;
        if (totalMinutes >= 10 * 60) return ChatFormatting.YELLOW;
        if (totalMinutes >= 5 * 60) return ChatFormatting.GOLD;
        return ChatFormatting.RED;
    }
}
