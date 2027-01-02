package com.evandev.remi.mixin.emi;

import com.evandev.remi.config.ReliableEmiConfig;
import com.evandev.remi.feature.creativemodetab.CreativeModeTabManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.search.EmiSearch;
import net.minecraft.client.searchtree.SuffixArray;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
//? if >=1.21
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = EmiSearch.class, remap = false)
public class EmiSearchMixin {

    @WrapOperation(
            method = "bake",
            //? if >=1.21 {
            slice = @Slice(
                    from = @At(value = "INVOKE", target = "Ldev/emi/emi/api/stack/EmiStack;getId()Lnet/minecraft/resources/ResourceLocation;"),
                    to = @At(value = "INVOKE", target = "Ldev/emi/emi/api/stack/EmiStack;getItemStack()Lnet/minecraft/world/item/ItemStack;")
            ),
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/searchtree/SuffixArray;add(Ljava/lang/Object;Ljava/lang/String;)V",
                    ordinal = 2
            )
            //?} else {
            /*at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/searchtree/SuffixArray;add(Ljava/lang/Object;Ljava/lang/String;)V",
                    ordinal = 4,
                    remap = true
            )
            *///?}
    )
    private static void wrapAddIdPathToNames(SuffixArray instance, Object object, String contents, Operation<Void> original) {
        if (ReliableEmiConfig.searchById) {
            original.call(instance, object, contents);
        }
    }

    @WrapOperation(
            method = "bake",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/searchtree/SuffixArray;add(Ljava/lang/Object;Ljava/lang/String;)V",
                    //? if >=1.21 {
                    ordinal = 1
                    //?} else {
                    /*ordinal = 1,
                    remap = true
                    *///?}
            )
    )
    private static void remi$skipIdTooltipLines(SuffixArray instance, Object object, String contents, Operation<Void> original, @Local(name = "stack") EmiStack stack) {
        if (ReliableEmiConfig.searchById || stack.getId() == null || !contents.equals(stack.getId().toString())) {
            original.call(instance, object, contents);
        }
    }

    @Inject(method = "search", at = @At("HEAD"))
    private static void onSearch(String query, CallbackInfo ci) {
        CreativeModeTabManager.onSearchQueryChanged(query);
    }
}
