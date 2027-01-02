package com.evandev.remi.mixin.emi;

import com.evandev.remi.config.ReliableEmiConfig;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.search.TooltipQuery;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Mixin(value = TooltipQuery.class, remap = false)
public class TooltipQueryMixin {

    @ModifyReturnValue(method = "getText", at = @At("RETURN"))
    private static List<Component> remi$skipIdLines(List<Component> lines, EmiStack stack) {
        if (ReliableEmiConfig.searchById || lines.isEmpty() || stack.getId() == null) return lines;
        String id = stack.getId().toString();
        return lines.stream().filter(line -> !line.getString().equals(id)).toList();
    }
}
