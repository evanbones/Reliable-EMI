package com.evandev.remi.integration.emi;

import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.registry.EmiStackList;
import dev.emi.emi.runtime.EmiHidden;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;

public class RemovedStacks {
    private static volatile Snapshot snapshot = new Snapshot(Set.of(), Set.of(), Set.of(), List.of());

    public static void update(List<EmiStack> before, List<EmiStack> after) {
        Set<EmiStack> kept = new ObjectOpenCustomHashSet<>(new EmiStackList.StrictHashStrategy());
        Set<Object> keptKeys = new HashSet<>();
        for (EmiStack stack : after) {
            kept.add(stack);
            keptKeys.add(stack.getKey());
        }
        Set<EmiStack> removed = new ObjectOpenCustomHashSet<>(new EmiStackList.StrictHashStrategy());
        Set<Object> removedKeys = new HashSet<>();
        for (EmiStack stack : before) {
            try {
                if (stack.isEmpty() || kept.contains(stack)) continue;
                removed.add(stack);
                if (!keptKeys.contains(stack.getKey())) removedKeys.add(stack.getKey());
            } catch (Throwable ignored) {
            }
        }
        snapshot = new Snapshot(kept, removed, removedKeys, List.copyOf(EmiStackList.invalidators));
    }

    public static boolean isRemoved(EmiStack stack) {
        if (EmiHidden.isDisabled(stack)) return true;
        Snapshot current = snapshot;
        if (current.kept.contains(stack)) return false;
        if (current.removed.contains(stack) || current.removedKeys.contains(stack.getKey())) return true;
        for (Predicate<EmiStack> invalidator : current.invalidators) {
            if (invalidator.test(stack)) return true;
        }
        return false;
    }

    private record Snapshot(Set<EmiStack> kept, Set<EmiStack> removed, Set<Object> removedKeys,
                            List<Predicate<EmiStack>> invalidators) {
    }
}
