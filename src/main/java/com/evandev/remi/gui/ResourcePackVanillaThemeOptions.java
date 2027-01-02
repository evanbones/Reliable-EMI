package com.evandev.remi.gui;

import com.evandev.ReliableEmi;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

public class ResourcePackVanillaThemeOptions {
    public static boolean useModernGuiSprites = false;
    public static int headerTextOffset = 0;
    public static int headerTextColor = -1;
    public static int extendBackgroundLeft = 0;
    public static int extendBackgroundTop = 0;
    public static int extendBackgroundRight = 0;
    public static int extendBackgroundBottom = 0;

    public static void reload() {
        try {
            var resourceManager = Minecraft.getInstance().getResourceManager();
            ResourceLocation id = ReliableEmi.res("vanilla_theme_options.json");
            var resource = resourceManager.getResource(id);
            if (resource.isPresent()) {
                try (var reader = resource.get().openAsReader()) {
                    parse(JsonParser.parseReader(reader).getAsJsonObject());
                }
            }
        } catch (Exception e) {
            ReliableEmi.LOGGER.error("Failed to load advanced theme config", e);
        }
    }

    public static void parse(JsonElement json) {
        try {
            if (!(json instanceof JsonObject obj)) throw new IllegalArgumentException("Not a JSON object");
            useModernGuiSprites = obj.has("useModernGuiSprites") && GsonHelper.getAsBoolean(obj, "useModernGuiSprites");
            headerTextColor = obj.has("headerTextColor") ? parseColorString(GsonHelper.getAsString(obj, "headerTextColor")) : -1;
            headerTextOffset = obj.has("headerTextOffset") ? GsonHelper.getAsInt(obj, "headerTextOffset") : 0;
            extendBackgroundLeft = obj.has("extendBackgroundLeft") ? GsonHelper.getAsInt(obj, "extendBackgroundLeft") : 0;
            extendBackgroundTop = obj.has("extendBackgroundTop") ? GsonHelper.getAsInt(obj, "extendBackgroundTop") : 0;
            extendBackgroundRight = obj.has("extendBackgroundRight") ? GsonHelper.getAsInt(obj, "extendBackgroundRight") : 0;
            extendBackgroundBottom = obj.has("extendBackgroundBottom") ? GsonHelper.getAsInt(obj, "extendBackgroundBottom") : 0;

        } catch (Exception e) {
            ReliableEmi.LOGGER.error("Failed to parse advanced theme config: {}", e.getMessage());
        }
    }

    private static int parseColorString(String color) {
        if (color.startsWith("#")) {
            color = color.substring(1);
        } else if (color.startsWith("0x")) {
            color = color.substring(2);
        }
        return (int) Long.parseLong(color, 16);
    }
}
