package com.evandev.remi.mixin.emi;

import com.evandev.remi.feature.stackgroup.EmiGroupStack;
import com.evandev.remi.integration.emi.RemovedStacks;
import com.evandev.remi.integration.emi.StackManager;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.registry.EmiStackList;
import dev.emi.emi.runtime.EmiReloadManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;

@Mixin(value = EmiStackList.class, remap = false)
public abstract class EmiStackListMixin {

    @Shadow
    public static List<EmiStack> stacks;
    @Unique
    private static List<EmiStack> remi$stacksBeforeBake = List.of();

    @Inject(method = "bake", at = @At("HEAD"))
    private static void remi$captureStacksBeforeBake(CallbackInfo ci) {
        remi$stacksBeforeBake = new ArrayList<>(stacks);
    }

    @Inject(method = "bake", at = @At("TAIL"))
    private static void remi$trackRemovedStacks(CallbackInfo ci) {
        RemovedStacks.update(remi$stacksBeforeBake, stacks);
        remi$stacksBeforeBake = List.of();
    }

    @Inject(method = "bakeFiltered", at = @At("TAIL"))
    private static void remi$invalidateGroupVisibilityCaches(CallbackInfo ci) {
        EmiGroupStack.onStackFilterChanged();
        if (EmiReloadManager.isLoaded()) {
            StackManager.onFilteredStacksChanged();
        }
    }
}
