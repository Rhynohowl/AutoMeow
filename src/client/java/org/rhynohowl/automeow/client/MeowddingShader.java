package org.rhynohowl.automeow.client;

import me.owdding.chroma.gradient.PrideShader;
import me.owdding.chroma.gradient.TextShaderKt;
import me.owdding.chroma.gradient.util.GradientDirection;
import me.owdding.chroma.gradient.util.GradientShader;
import net.minecraft.network.chat.Style;
import java.util.ArrayList;
import java.util.List;

public final class MeowddingShader {
    public static List<String> presetNames() {
        List<String> names = new ArrayList<>();
        for (PrideShader preset : PrideShader.values()) {
            names.add(preset.name());
        }
        return names;
    }

    public static Style withGradient(Style style) {
        List<Integer> colours = presetColours();
        if (colours == null) {
            colours = customColours();
        }
        if (colours.size() < 2) return style;

        GradientShader shader = new GradientShader(
                colours,
                GradientDirection.valueOf(ModState.GRADIENT_DIRECTION),
                ModState.GRADIENT_SPEED,
                1f,
                false
        );
        return TextShaderKt.withTextShader(style, shader);
    }

    private static List<Integer> presetColours() {
        if (ModState.CUSTOM_GRADIENT_PRESET.equals(ModState.GRADIENT_PRESET)) return null;
        for (PrideShader preset : PrideShader.values()) {
            if (preset.name().equals(ModState.GRADIENT_PRESET)) return new ArrayList<>(preset.getColors());
        }
        return null;
    }

    private static List<Integer> customColours() {
        List<Integer> colours = new ArrayList<>();
        for (String hex : ModState.GRADIENT_COLOURS) {
            Integer parsed = ChatUtil.parseHexColour(hex);
            if (parsed != null) colours.add(parsed);
        }
        return colours;
    }
}