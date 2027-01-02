package com.evandev.remi.gui;

import com.evandev.ReliableEmi;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

public class ResourcePackVanillaThemeOptions {
    private static final ResourceLocation LOCATION = ReliableEmi.res("vanilla_theme_options.json");

    public static boolean useModernGuiSprites;
    public static int headerTextOffset;
    public static int headerTextColor = -1;
    public static int extendBackgroundLeft;
    public static int extendBackgroundTop;
    public static int extendBackgroundRight;
    public static int extendBackgroundBottom;

    public static void reload() {
        apply(new JsonObject());

        var resource = Minecraft.getInstance().getResourceManager().getResource(LOCATION);
        if (resource.isEmpty()) return;

        try (var reader = resource.get().openAsReader()) {
            apply(GsonHelper.parse(reader));
        } catch (Exception e) {
            ReliableEmi.LOGGER.error("Failed to load {} from {}", LOCATION, resource.get().sourcePackId(), e);
            apply(new JsonObject());
        }
    }

    private static void apply(JsonObject json) {
        useModernGuiSprites = GsonHelper.getAsBoolean(json, "useModernGuiSprites", false);
        headerTextOffset = GsonHelper.getAsInt(json, "headerTextOffset", 0);
        headerTextColor = parseColor(GsonHelper.getAsString(json, "headerTextColor", "#ffffffff"));
        extendBackgroundLeft = GsonHelper.getAsInt(json, "extendBackgroundLeft", 0);
        extendBackgroundTop = GsonHelper.getAsInt(json, "extendBackgroundTop", 0);
        extendBackgroundRight = GsonHelper.getAsInt(json, "extendBackgroundRight", 0);
        extendBackgroundBottom = GsonHelper.getAsInt(json, "extendBackgroundBottom", 0);
    }

    private static int parseColor(String color) {
        if (color.startsWith("#")) {
            color = color.substring(1);
        } else if (color.startsWith("0x")) {
            color = color.substring(2);
        }
        return Integer.parseUnsignedInt(color, 16);
    }
}
