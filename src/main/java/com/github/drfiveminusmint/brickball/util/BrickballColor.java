package com.github.drfiveminusmint.brickball.util;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.world.block.BlockTypes;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.inventory.meta.trim.ArmorTrim;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;

public record BrickballColor(String[] names, Color bukkitColor, NamedTextColor textColor, BaseBlock frameType, BaseBlock paneType,
                             Material displayMaterial, @Nullable String permission, @Nullable ArmorTrim trim) {
    public static final BrickballColor BLACK = new BrickballColor(new String[]{"black"}, Color.BLACK, NamedTextColor.BLACK, BlockTypes.BLACK_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.BLACK_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.BLACK_CONCRETE, null, null);
    public static final BrickballColor BLUE = new BrickballColor(new String[]{"blue", "darkblue"}, Color.BLUE, NamedTextColor.BLUE, BlockTypes.BLUE_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.BLUE_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.BLUE_CONCRETE, null, null);
    public static final BrickballColor CYAN = new BrickballColor(new String[]{"cyan", "darkaqua", "teal"}, Color.TEAL, NamedTextColor.DARK_AQUA, BlockTypes.CYAN_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.CYAN_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.CYAN_CONCRETE, null, null);
    public static final BrickballColor GRAY = new BrickballColor(new String[]{"gray", "grey", "darkgray", "darkgrey"}, Color.GRAY, NamedTextColor.DARK_GRAY, BlockTypes.GRAY_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.GRAY_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.GRAY_CONCRETE, null, null);
    public static final BrickballColor GREEN = new BrickballColor(new String[]{"green", "darkgreen"}, Color.GREEN, NamedTextColor.DARK_GREEN, BlockTypes.GREEN_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.GREEN_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.GREEN_CONCRETE, null, null);
    public static final BrickballColor LIGHT_BLUE = new BrickballColor(new String[]{"lightblue", "aqua", "lightaqua"}, Color.AQUA, NamedTextColor.AQUA, BlockTypes.LIGHT_BLUE_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.LIGHT_BLUE_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.LIGHT_BLUE_CONCRETE, null, null);
    public static final BrickballColor LIGHT_GRAY = new BrickballColor(new String[]{"lightgray", "lightgrey", "silver"}, Color.SILVER, NamedTextColor.GRAY, BlockTypes.LIGHT_GRAY_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.LIGHT_GRAY_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.LIGHT_GRAY_CONCRETE, null, null);
    public static final BrickballColor LIME = new BrickballColor(new String[]{"lime", "limegreen", "lightgreen"}, Color.LIME, NamedTextColor.GREEN, BlockTypes.LIME_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.LIME_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.LIME_CONCRETE, null, null);
    public static final BrickballColor MAGENTA = new BrickballColor(new String[]{"magenta", "fuchsia", "lightpurple"}, Color.FUCHSIA, NamedTextColor.LIGHT_PURPLE, BlockTypes.MAGENTA_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.MAGENTA_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.MAGENTA_CONCRETE, null, null);
    public static final BrickballColor ORANGE = new BrickballColor(new String[]{"orange", "gold"}, Color.ORANGE, NamedTextColor.GOLD, BlockTypes.ORANGE_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.ORANGE_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.ORANGE_CONCRETE, null, null);
    // WHY THE FUCK IS THIS NOT A NAMED COLOR
    public static final BrickballColor PINK = new BrickballColor(new String[]{"pink"}, Color.fromRGB(0xB6687F), NamedTextColor.LIGHT_PURPLE, BlockTypes.PINK_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.PINK_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.PINK_CONCRETE, null, null);
    public static final BrickballColor PURPLE = new BrickballColor(new String[]{"purple", "darkpurple"}, Color.PURPLE, NamedTextColor.DARK_PURPLE, BlockTypes.PURPLE_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.PURPLE_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.PURPLE_CONCRETE, null, null);
    public static final BrickballColor RED = new BrickballColor(new String[]{"red"}, Color.RED, NamedTextColor.RED, BlockTypes.RED_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.RED_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.RED_CONCRETE, null, null);
    public static final BrickballColor WHITE = new BrickballColor(new String[]{"white"}, Color.WHITE, NamedTextColor.WHITE, BlockTypes.WHITE_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.WHITE_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.WHITE_CONCRETE, null, null);
    public static final BrickballColor YELLOW = new BrickballColor(new String[]{"yellow"}, Color.YELLOW, NamedTextColor.YELLOW, BlockTypes.YELLOW_STAINED_GLASS.getDefaultState().toBaseBlock(), BlockTypes.YELLOW_STAINED_GLASS_PANE.getDefaultState().toBaseBlock(), Material.YELLOW_CONCRETE, null, null);
    private static final Set<BrickballColor> baseColors = Set.of(BLACK, BLUE, CYAN, GRAY, GREEN, LIGHT_BLUE, LIGHT_GRAY, LIME, MAGENTA, ORANGE, PINK, PURPLE, RED, WHITE, YELLOW);

    private static final Set<BrickballColor> customColors = new HashSet<>();

    public static @Nullable BrickballColor getNamedColor(String alias) {
        for (BrickballColor color : baseColors)
            for (String s : color.names())
                if (s.equalsIgnoreCase(alias))
                    return color;
        for (BrickballColor color : customColors)
            for (String s : color.names())
                if (s.equalsIgnoreCase(alias))
                    return color;
        return null;
    }

    public static void clearCustomColors() {
        customColors.clear();
    }

    public static void defineCustomColor(BrickballColor color) {
        customColors.add(color);
    }

    public static Set<BrickballColor> getBaseColors() {
        return baseColors;
    }

    public static Set<BrickballColor> allColors() {
        Set<BrickballColor> s = new HashSet<>();
        s.addAll(baseColors);
        s.addAll(customColors);
        return s;
    }
}
