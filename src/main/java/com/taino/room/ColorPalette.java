package com.taino.room;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/**
 * Room color bands. Ids are stable; RGB used for maximin assignment so
 * consecutive members get maximally different hues.
 */
public final class ColorPalette {

    public record Swatch(String id, int r, int g, int b) {
        double[] lab() {
            return rgbToLab(r, g, b);
        }
    }

    private static final Map<String, List<Swatch>> BY_THEME;

    static {
        Map<String, List<Swatch>> map = new LinkedHashMap<>();
        // Order is deliberately mixed (not purple-first). Distance-aware pick ignores order.
        map.put("newyear", List.of(
                swatch("ny-pine", 0x1B6B4A),
                swatch("ny-spark", 0xF0C44A),
                swatch("ny-berry", 0xC6284A),
                swatch("ny-frost", 0x6EB4D8),
                swatch("ny-cocoa", 0x7A4A32),
                swatch("ny-midnight", 0x1A2744),
                swatch("ny-dawn", 0xF4A3B5),
                swatch("ny-north", 0x3F7F9A),
                swatch("ny-snow", 0xE8EEF3),
                swatch("ny-plum", 0x6B2D6E)
        ));
        map.put("autumn", List.of(
                swatch("au-pumpkin", 0xE86A1F),
                swatch("au-moss", 0x4A6B2E),
                swatch("au-rowan", 0xC23A2E),
                swatch("au-honey", 0xE2B84A),
                swatch("au-grape", 0x6A3050),
                swatch("au-sand", 0xE8C98A),
                swatch("au-olive", 0x3E4A38),
                swatch("au-fog", 0xC8C0B4),
                swatch("au-chestnut", 0x6B3E32),
                swatch("au-smoke", 0x8D847C)
        ));
        map.put("birthday", List.of(
                swatch("bd-lemon", 0xF5D03A),
                swatch("bd-sky", 0x4AA8E8),
                swatch("bd-coral", 0xFF6F61),
                swatch("bd-mint", 0x2EBF7A),
                swatch("bd-fuchsia", 0xD81B60),
                swatch("bd-ink", 0x2C2C54),
                swatch("bd-peach", 0xFFB07A),
                swatch("bd-lime", 0xA8C92A),
                swatch("bd-sugar", 0xFF6FA8),
                swatch("bd-lilac", 0x9B6BC9)
        ));
        map.put("casual", List.of(
                swatch("cs-leaf", 0x4F8F4A),
                swatch("cs-berry", 0xE04B78),
                swatch("cs-sky", 0x5A9FCB),
                swatch("cs-sand", 0xE2B86A),
                swatch("cs-ink", 0x2F2430),
                swatch("cs-mint", 0x6DB89A),
                swatch("cs-peach", 0xE89A6E),
                swatch("cs-lilac", 0x9A78C4),
                swatch("cs-cream", 0xF3E6D8),
                swatch("cs-fog", 0xB0AAA4)
        ));
        BY_THEME = Collections.unmodifiableMap(map);
    }

    private ColorPalette() {
    }

    public static List<String> forTheme(String theme) {
        return swatches(theme).stream().map(Swatch::id).toList();
    }

    public static List<Swatch> swatches(String theme) {
        return BY_THEME.getOrDefault(normalize(theme), BY_THEME.get("newyear"));
    }

    public static Optional<Swatch> find(String theme, String colorId) {
        if (colorId == null) {
            return Optional.empty();
        }
        // overflow ids look like "ny-frost-kx9…" — match by prefix of known id
        for (Swatch swatch : swatches(theme)) {
            if (colorId.equals(swatch.id()) || colorId.startsWith(swatch.id() + "-")) {
                return Optional.of(swatch);
            }
        }
        for (List<Swatch> list : BY_THEME.values()) {
            for (Swatch swatch : list) {
                if (colorId.equals(swatch.id()) || colorId.startsWith(swatch.id() + "-")) {
                    return Optional.of(swatch);
                }
            }
        }
        return Optional.empty();
    }

    public static boolean isKnownTheme(String theme) {
        return BY_THEME.containsKey(normalize(theme));
    }

    /**
     * Among free palette colors, pick the one farthest (CIEDE76 in Lab) from already used.
     * If none used yet, pick uniformly at random via caller-supplied index.
     */
    public static String pickDistinct(String theme, List<String> usedColorIds, int randomIndex) {
        List<Swatch> palette = swatches(theme);
        List<Swatch> free = new ArrayList<>();
        for (Swatch swatch : palette) {
            boolean taken = false;
            for (String used : usedColorIds) {
                if (used != null && (used.equals(swatch.id()) || used.startsWith(swatch.id() + "-"))) {
                    taken = true;
                    break;
                }
            }
            if (!taken) {
                free.add(swatch);
            }
        }
        if (free.isEmpty()) {
            Swatch base = palette.get(Math.floorMod(randomIndex, palette.size()));
            return base.id() + "-" + Long.toString(System.nanoTime(), 36);
        }
        if (usedColorIds == null || usedColorIds.isEmpty()) {
            return free.get(Math.floorMod(randomIndex, free.size())).id();
        }
        List<double[]> usedLab = new ArrayList<>();
        for (String used : usedColorIds) {
            find(theme, used).ifPresent(s -> usedLab.add(s.lab()));
        }
        if (usedLab.isEmpty()) {
            return free.get(Math.floorMod(randomIndex, free.size())).id();
        }
        Swatch best = free.get(0);
        double bestScore = -1;
        for (Swatch candidate : free) {
            double[] lab = candidate.lab();
            double min = Double.POSITIVE_INFINITY;
            for (double[] other : usedLab) {
                min = Math.min(min, deltaE(lab, other));
            }
            if (min > bestScore) {
                bestScore = min;
                best = candidate;
            }
        }
        return best.id();
    }

    private static Swatch swatch(String id, int rgb) {
        return new Swatch(id, (rgb >> 16) & 0xFF, (rgb >> 8) & 0xFF, rgb & 0xFF);
    }

    private static String normalize(String theme) {
        return theme == null ? "" : theme.trim().toLowerCase(Locale.ROOT);
    }

    private static double[] rgbToLab(int r, int g, int b) {
        double rr = pivotRgb(r / 255.0);
        double gg = pivotRgb(g / 255.0);
        double bb = pivotRgb(b / 255.0);
        double x = pivotXyz((0.4124 * rr + 0.3576 * gg + 0.1805 * bb) / 0.95047);
        double y = pivotXyz((0.2126 * rr + 0.7152 * gg + 0.0722 * bb));
        double z = pivotXyz((0.0193 * rr + 0.1192 * gg + 0.9505 * bb) / 1.08883);
        return new double[]{116 * y - 16, 500 * (x - y), 200 * (y - z)};
    }

    private static double pivotRgb(double c) {
        return c > 0.04045 ? Math.pow((c + 0.055) / 1.055, 2.4) : c / 12.92;
    }

    private static double pivotXyz(double c) {
        return c > 0.008856 ? Math.pow(c, 1.0 / 3.0) : (7.787 * c) + (16.0 / 116.0);
    }

    private static double deltaE(double[] a, double[] b) {
        double dl = a[0] - b[0];
        double da = a[1] - b[1];
        double db = a[2] - b[2];
        return Math.sqrt(dl * dl + da * da + db * db);
    }
}
