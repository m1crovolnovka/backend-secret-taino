package com.taino.room;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Room color bands: 100 festive swatches per theme, unique RGB each.
 * Assignment uses maximin Lab distance so neighbours in a room stay visually distinct.
 */
public final class ColorPalette {

    public record Swatch(String id, int r, int g, int b) {
        double[] lab() {
            return rgbToLab(r, g, b);
        }

        public String hex() {
            return String.format("#%02X%02X%02X", r, g, b);
        }
    }

    private static final Map<String, List<Swatch>> BY_THEME;

    static {
        Map<String, List<Swatch>> map = new LinkedHashMap<>();
        map.put("newyear", List.of(
                swatch("ny-hvoya", 0x0F7A45),
                swatch("ny-iskra", 0xF5C400),
                swatch("ny-klyukva", 0xD61F4A),
                swatch("ny-iney", 0xA8D8EA),
                swatch("ny-kakao", 0x8B4518),
                swatch("ny-polnoch", 0x14213D),
                swatch("ny-zarya", 0xFF8FAB),
                swatch("ny-sever", 0x2A6F8F),
                swatch("ny-sneg", 0xF2F5F8),
                swatch("ny-sliva", 0x7B2D8E),
                swatch("ny-yantar", 0xFF9F1C),
                swatch("ny-biryuza", 0x0D9488),
                swatch("ny-bagrec", 0x9B1B30),
                swatch("ny-laym", 0x84CC16),
                swatch("ny-indigo", 0x4338CA),
                swatch("ny-korall", 0xFF6B4A),
                swatch("ny-slanec", 0x64748B),
                swatch("ny-zoloto", 0xD4A017),
                swatch("ny-fiolet", 0xA855F7),
                swatch("ny-myata", 0x34D399),
                swatch("ny-moroshka", 0xF0A500),
                swatch("ny-glintveyn", 0x8B1E3F),
                swatch("ny-el", 0x1B4332),
                swatch("ny-sosulka", 0xCFFAFE),
                swatch("ny-varezhka", 0xE11D48),
                swatch("ny-imbir", 0xD97706),
                swatch("ny-korica", 0x9A3412),
                swatch("ny-mandarin", 0xF97316),
                swatch("ny-shampanskoe", 0xFDE68A),
                swatch("ny-pudra", 0xFBCFE8),
                swatch("ny-polyarnaya", 0x38BDF8),
                swatch("ny-zvezdnyy", 0xFDE047),
                swatch("ny-salyut", 0xEF4444),
                swatch("ny-mishura", 0xA3E635),
                swatch("ny-karamel", 0xE4881D),
                swatch("ny-kedr", 0x3F6212),
                swatch("ny-ryabina", 0xDC2626),
                swatch("ny-vishnya", 0xBE123C),
                swatch("ny-granat", 0x9F1239),
                swatch("ny-lavanda", 0xA78BFA),
                swatch("ny-oblako", 0xE2E8F0),
                swatch("ny-led", 0xBAE6FD),
                swatch("ny-ugol", 0x1F2937),
                swatch("ny-pepel", 0x9CA3AF),
                swatch("ny-med", 0xB45309),
                swatch("ny-bronza", 0xA16207),
                swatch("ny-sapfir", 0x1D4ED8),
                swatch("ny-izumrud", 0x059669),
                swatch("ny-rubin", 0xEC2E5F),
                swatch("ny-topaz", 0xF59E0B),
                swatch("ny-zhemchug", 0xF8FAFC),
                swatch("ny-marmelad", 0xFB923C),
                swatch("ny-pryanik", 0x92400E),
                swatch("ny-vanil", 0xFEF3C7),
                swatch("ny-shokolad", 0x78350F),
                swatch("ny-slivki", 0xFFF7ED),
                swatch("ny-snegir", 0xB91C1C),
                swatch("ny-olen", 0xAC731E),
                swatch("ny-hrustal", 0xE0F2FE),
                swatch("ny-perlamutr", 0xFCE7F3),
                swatch("ny-akvamarin", 0x22D3EE),
                swatch("ny-malahit", 0x047857),
                swatch("ny-opal", 0xF5D0FE),
                swatch("ny-ametist", 0x7C3AED),
                swatch("ny-vasilek", 0x3B82F6),
                swatch("ny-okean", 0x0369A1),
                swatch("ny-polyana", 0x4ADE80),
                swatch("ny-zakat", 0x04842D),
                swatch("ny-rassvet", 0xFDA4AF),
                swatch("ny-polnolunie", 0xCBD5E1),
                swatch("ny-siyanie", 0x67E8F9),
                swatch("ny-metel", 0xF1F5F9),
                swatch("ny-vyuga", 0x94A3B8),
                swatch("ny-girlyanda", 0x22C55E),
                swatch("ny-svecha", 0xFBBF24),
                swatch("ny-ogonek", 0x0F9544),
                swatch("ny-kolokolchik", 0xFACC15),
                swatch("ny-sharik", 0xFA555B),
                swatch("ny-moroz", 0x7DD3FC),
                swatch("ny-steklo", 0xE0E7FF),
                swatch("ny-noyabr", 0x78716C),
                swatch("ny-dekabr", 0x1E3A5F),
                swatch("ny-kanun", 0x312E81),
                swatch("ny-kuranty", 0xCA8A04),
                swatch("ny-elka", 0x166534),
                swatch("ny-shishka", 0x834626),
                swatch("ny-hvoynyy", 0x14532D),
                swatch("ny-vatrushka", 0x08F7A1),
                swatch("ny-beze", 0xFFF1F2),
                swatch("ny-kashtan", 0x7C2D12),
                swatch("ny-funduk", 0x9D5125),
                swatch("ny-mindal", 0xD6B48B),
                swatch("ny-glyase", 0xE7E5E4),
                swatch("ny-kakaopyl", 0xB78435),
                swatch("ny-snezhnaya", 0x030B13),
                swatch("ny-ledyanaya", 0xA5F3FC),
                swatch("ny-teplaya", 0xFDBA74),
                swatch("ny-severnaya", 0x0E7490),
                swatch("ny-polyarka", 0x0284C7),
                swatch("ny-zimnik", 0x334155)
        ));
        map.put("autumn", List.of(
                swatch("au-tykva", 0xEA580C),
                swatch("au-moh", 0x3F6212),
                swatch("au-ryabina", 0xDC2626),
                swatch("au-med", 0xEAB308),
                swatch("au-vinograd", 0x7E22CE),
                swatch("au-pesok", 0xE7C07A),
                swatch("au-oliva", 0x365314),
                swatch("au-tuman", 0xA8A29E),
                swatch("au-kashtan", 0x7C2D12),
                swatch("au-dym", 0x78716C),
                swatch("au-yantar", 0xFF9F1C),
                swatch("au-biryuza", 0x0D9488),
                swatch("au-bagrec", 0x9B1B30),
                swatch("au-laym", 0x84CC16),
                swatch("au-indigo", 0x4338CA),
                swatch("au-korall", 0xFF6B4A),
                swatch("au-slanec", 0x64748B),
                swatch("au-zoloto", 0xD4A017),
                swatch("au-fiolet", 0xA855F7),
                swatch("au-myata", 0x34D399),
                swatch("au-klen", 0xC2410C),
                swatch("au-zhelud", 0x78350F),
                swatch("au-listva", 0x65A30D),
                swatch("au-izmoroz", 0xE2E8F0),
                swatch("au-grib", 0xB3B3B5),
                swatch("au-boloto", 0x41642B),
                swatch("au-glina", 0xB45309),
                swatch("au-rzhavchina", 0x9A3412),
                swatch("au-ohra", 0xCA8A04),
                swatch("au-siena", 0xA54529),
                swatch("au-terrakota", 0xCD5223),
                swatch("au-korica", 0xB05640),
                swatch("au-muskat", 0x854D0E),
                swatch("au-gvozdika", 0x9F1239),
                swatch("au-shipovnik", 0xE11D48),
                swatch("au-brusnika", 0xBE123C),
                swatch("au-klyukva", 0xD61F4A),
                swatch("au-ezhevika", 0x4C1D95),
                swatch("au-chernika", 0x1E3A8A),
                swatch("au-sliva", 0x7B2D8E),
                swatch("au-buryy", 0x834626),
                swatch("au-ryzhiy", 0xF56923),
                swatch("au-mednyy", 0xBF6420),
                swatch("au-bronzovyy", 0xA16207),
                swatch("au-olovyannyy", 0x94A3B8),
                swatch("au-sedoy", 0x6F85A2),
                swatch("au-paporotnik", 0x166534),
                swatch("au-hvoya", 0x0F7A45),
                swatch("au-piniya", 0x14532D),
                swatch("au-kedr", 0x4A7329),
                swatch("au-dub", 0x8E573D),
                swatch("au-bereza", 0xF5F5F4),
                swatch("au-iva", 0xBEC4CC),
                swatch("au-osina", 0xD6D3D1),
                swatch("au-veresk", 0xC084FC),
                swatch("au-lavanda", 0xA78BFA),
                swatch("au-shalfey", 0x84A98C),
                swatch("au-chabrec", 0x6B7280),
                swatch("au-rozmarin", 0x4D7C0F),
                swatch("au-lavrovyy", 0x4C7542),
                swatch("au-tykvennyy", 0xF97316),
                swatch("au-karamel", 0xD97706),
                swatch("au-patoka", 0x92400E),
                swatch("au-klenovyy", 0xE7373D),
                swatch("au-greckiy", 0x996854),
                swatch("au-funduk", 0x9D5125),
                swatch("au-zheludevyy", 0xA8623C),
                swatch("au-kashtanovyy", 0x873E29),
                swatch("au-orehovyy", 0xAC731E),
                swatch("au-kofeynyy", 0xA4796B),
                swatch("au-kakao", 0x8B4518),
                swatch("au-espresso", 0x451A03),
                swatch("au-latte", 0xD6B48B),
                swatch("au-kapuchino", 0xB78435),
                swatch("au-tryufel", 0x44403C),
                swatch("au-shokolad", 0xAF8A82),
                swatch("au-iriskovyy", 0xE4881D),
                swatch("au-vafelnyy", 0xFDE68A),
                swatch("au-medovyy", 0xFBBF24),
                swatch("au-pryanyy", 0xD8633A),
                swatch("au-zakatnyy", 0x04842D),
                swatch("au-rassvetnyy", 0xFDA4AF),
                swatch("au-sumerechnyy", 0x6366F1),
                swatch("au-poldnevnyy", 0xFACC15),
                swatch("au-osenniy", 0x007A3A),
                swatch("au-noyabrskiy", 0x838283),
                swatch("au-oktyabrskiy", 0xE37451),
                swatch("au-sentyabrskiy", 0xD59B1B),
                swatch("au-bagryanyy", 0xB91C1C),
                swatch("au-purpurnyy", 0x8933E5),
                swatch("au-rubinovyy", 0xEC2E5F),
                swatch("au-granatovyy", 0xAA2350),
                swatch("au-vishnevyy", 0xC92353),
                swatch("au-bordovyy", 0x7F1D1D),
                swatch("au-malinovyy", 0xDB2777),
                swatch("au-alyy", 0xEF4444),
                swatch("au-oranzhevyy", 0x0F9544),
                swatch("au-mandarinovyy", 0xFB923C),
                swatch("au-persikovyy", 0xFDBA74),
                swatch("au-abrikosovyy", 0x08CB8B)
        ));
        map.put("birthday", List.of(
                swatch("bd-limon", 0xFACC15),
                swatch("bd-nebo", 0x0EA5E9),
                swatch("bd-korall", 0xFF6B4A),
                swatch("bd-myata", 0x34D399),
                swatch("bd-fuksiya", 0xDB2777),
                swatch("bd-chernila", 0x1E1B4B),
                swatch("bd-persik", 0xFB923C),
                swatch("bd-laym", 0x84CC16),
                swatch("bd-sahar", 0xFF4D8D),
                swatch("bd-siren", 0x8B5CF6),
                swatch("bd-yantar", 0xFF9F1C),
                swatch("bd-biryuza", 0x0D9488),
                swatch("bd-bagrec", 0x9B1B30),
                swatch("bd-les", 0x15803D),
                swatch("bd-indigo", 0x4338CA),
                swatch("bd-oranzh", 0xF97316),
                swatch("bd-slanec", 0x64748B),
                swatch("bd-zoloto", 0xD4A017),
                swatch("bd-fiolet", 0xA855F7),
                swatch("bd-cian", 0x06B6D4),
                swatch("bd-sharik", 0xEF4444),
                swatch("bd-konfetti", 0xF472B6),
                swatch("bd-bant", 0xEC4899),
                swatch("bd-tort", 0xFDE68A),
                swatch("bd-krem", 0xFEF3C7),
                swatch("bd-beze", 0xFFF1F2),
                swatch("bd-marshmellou", 0xFCE7F3),
                swatch("bd-zhele", 0xFF83CD),
                swatch("bd-marmelad", 0x06A353),
                swatch("bd-ledenec", 0xFA555B),
                swatch("bd-vanil", 0x0904DE),
                swatch("bd-karamel", 0xD97706),
                swatch("bd-shokolad", 0x78350F),
                swatch("bd-klubnika", 0xE11D48),
                swatch("bd-malina", 0xE6388E),
                swatch("bd-chernika", 0x1E3A8A),
                swatch("bd-vishnya", 0xBE123C),
                swatch("bd-arbuz", 0xF43F5E),
                swatch("bd-dynya", 0xA3E635),
                swatch("bd-ananas", 0x05DD2C),
                swatch("bd-kivi", 0x8FDD2D),
                swatch("bd-mango", 0x11B46A),
                swatch("bd-papayya", 0x04842D),
                swatch("bd-kokos", 0xFFF7ED),
                swatch("bd-banan", 0xFDE047),
                swatch("bd-greypfrut", 0xFB7185),
                swatch("bd-laymovyy", 0xAEF74C),
                swatch("bd-myatnyy", 0x2DD4BF),
                swatch("bd-mentol", 0x5EEAD4),
                swatch("bd-evkalipt", 0x0F766E),
                swatch("bd-roza", 0xFF5075),
                swatch("bd-pion", 0x06829C),
                swatch("bd-tyulpan", 0x0A94E4),
                swatch("bd-narciss", 0x08F15E),
                swatch("bd-orhideya", 0xC026D3),
                swatch("bd-iris", 0x6366F1),
                swatch("bd-fialka", 0x966D0D),
                swatch("bd-vasilek", 0x3B82F6),
                swatch("bd-nezabudka", 0x60A5FA),
                swatch("bd-gortenziya", 0xA5B4FC),
                swatch("bd-shampanskoe", 0x08F7A1),
                swatch("bd-igristoe", 0xFEF08A),
                swatch("bd-pudra", 0xFBCFE8),
                swatch("bd-blestki", 0x1308B8),
                swatch("bd-glitter", 0xE879F9),
                swatch("bd-raduga", 0x15A5FB),
                swatch("bd-neon", 0x22D3EE),
                swatch("bd-plazma", 0xB3660E),
                swatch("bd-kometa", 0x38BDF8),
                swatch("bd-salyut", 0x056672),
                swatch("bd-svecha", 0xFBBF24),
                swatch("bd-ogonek", 0x0F9544),
                swatch("bd-iskorka", 0x06D03B),
                swatch("bd-zvezdochka", 0x10EE43),
                swatch("bd-luna", 0xE2E8F0),
                swatch("bd-solnce", 0xF59E0B),
                swatch("bd-rassvet", 0xFDA4AF),
                swatch("bd-zakat", 0x1AA65B),
                swatch("bd-oblako", 0xEDF907),
                swatch("bd-vata", 0xF8FAFC),
                swatch("bd-zefir", 0x06E0FF),
                swatch("bd-plombir", 0x0A0804),
                swatch("bd-tiramisu", 0xA16207),
                swatch("bd-ekler", 0x834626),
                swatch("bd-ponchik", 0x1193B3),
                swatch("bd-kapkeyk", 0xF9A8D4),
                swatch("bd-makaron", 0x04B9EB),
                swatch("bd-praline", 0x92400E),
                swatch("bd-tryufel", 0x44403C),
                swatch("bd-funduk", 0x9D5125),
                swatch("bd-ametist", 0x7C3AED),
                swatch("bd-sapfir", 0x1D4ED8),
                swatch("bd-izumrud", 0x059669),
                swatch("bd-rubin", 0xEC2E5F),
                swatch("bd-topaz", 0x00AF22),
                swatch("bd-opal", 0xF5D0FE),
                swatch("bd-zhemchug", 0x030B13),
                swatch("bd-perlamutr", 0x07F80A),
                swatch("bd-hrustal", 0xE0F2FE),
                swatch("bd-almaz", 0xEB0315)
        ));
        map.put("casual", List.of(
                swatch("cs-list", 0x16A34A),
                swatch("cs-yagoda", 0xE11D48),
                swatch("cs-nebo", 0x0EA5E9),
                swatch("cs-pesok", 0xE7C07A),
                swatch("cs-chernila", 0x1E1B4B),
                swatch("cs-myata", 0x34D399),
                swatch("cs-persik", 0xFB923C),
                swatch("cs-siren", 0x8B5CF6),
                swatch("cs-krem", 0xFEF3C7),
                swatch("cs-tuman", 0xA8A29E),
                swatch("cs-yantar", 0xFF9F1C),
                swatch("cs-biryuza", 0x0D9488),
                swatch("cs-bagrec", 0x9B1B30),
                swatch("cs-laym", 0x84CC16),
                swatch("cs-indigo", 0x4338CA),
                swatch("cs-korall", 0xFF6B4A),
                swatch("cs-slanec", 0x64748B),
                swatch("cs-zoloto", 0xD4A017),
                swatch("cs-fiolet", 0xA855F7),
                swatch("cs-cian", 0x06B6D4),
                swatch("cs-kamen", 0x78716C),
                swatch("cs-galka", 0xB3B3B5),
                swatch("cs-rakushka", 0xFDE68A),
                swatch("cs-more", 0x0284C7),
                swatch("cs-briz", 0x7DD3FC),
                swatch("cs-volna", 0x19B600),
                swatch("cs-pena", 0xF8FAFC),
                swatch("cs-dyuna", 0xF2D191),
                swatch("cs-tropinka", 0xA16207),
                swatch("cs-polyana", 0x4ADE80),
                swatch("cs-lug", 0x55EF97),
                swatch("cs-pole", 0xCA8A04),
                swatch("cs-roscha", 0x166534),
                swatch("cs-sad", 0x22C55E),
                swatch("cs-ogorod", 0x65A30D),
                swatch("cs-teplica", 0x86EFAC),
                swatch("cs-balkon", 0x94A3B8),
                swatch("cs-okno", 0xBAE6FD),
                swatch("cs-podokonnik", 0xE7E5E4),
                swatch("cs-shtora", 0xC4B5FD),
                swatch("cs-len", 0xF2F6FB),
                swatch("cs-hlopok", 0xF5F5F4),
                swatch("cs-sherst", 0xD6D3D1),
                swatch("cs-shelk", 0xFCE7F3),
                swatch("cs-barhat", 0x7C3AED),
                swatch("cs-zamsha", 0xAC731E),
                swatch("cs-kozha", 0x78350F),
                swatch("cs-bumaga", 0x030B13),
                swatch("cs-karton", 0xD6B48B),
                swatch("cs-mel", 0xF1F5F9),
                swatch("cs-ugol", 0x1F2937),
                swatch("cs-grafit", 0x374151),
                swatch("cs-sepiya", 0x92400E),
                swatch("cs-ohra", 0xD59B1B),
                swatch("cs-umbra", 0x834626),
                swatch("cs-siena", 0x9A3412),
                swatch("cs-kinovar", 0xDC2626),
                swatch("cs-lazur", 0x0D95DE),
                swatch("cs-ultramarin", 0x1D4ED8),
                swatch("cs-kobalt", 0x1E40AF),
                swatch("cs-hrom", 0x9FB4CF),
                swatch("cs-med", 0xB45309),
                swatch("cs-bronza", 0xB78435),
                swatch("cs-latun", 0xE0AC32),
                swatch("cs-olovo", 0xCBD5E1),
                swatch("cs-stal", 0x6F85A2),
                swatch("cs-chugun", 0x2A3A4E),
                swatch("cs-alyuminiy", 0xE2E8F0),
                swatch("cs-titan", 0xAAC5E6),
                swatch("cs-nikel", 0xBEC4CC),
                swatch("cs-mhi", 0x3F6212),
                swatch("cs-paporotnik", 0x21764B),
                swatch("cs-hvosch", 0x4D7C0F),
                swatch("cs-iva", 0xC9D5E3),
                swatch("cs-bereza", 0x00060B),
                swatch("cs-osina", 0xE1E4E8),
                swatch("cs-yasen", 0xD4E6FA),
                swatch("cs-klen", 0xC2410C),
                swatch("cs-dub", 0x8E573D),
                swatch("cs-buk", 0xE1C5A2),
                swatch("cs-chay", 0xC2954C),
                swatch("cs-kofe", 0x996854),
                swatch("cs-kakao", 0x8B4518),
                swatch("cs-moloko", 0xFFFBEB),
                swatch("cs-slivki", 0xFFF7ED),
                swatch("cs-med2", 0xEAB308),
                swatch("cs-varene", 0xBE123C),
                swatch("cs-sirop", 0xF59E0B),
                swatch("cs-sok", 0xF97316),
                swatch("cs-limonad", 0xFDE047),
                swatch("cs-rassvet", 0xFDA4AF),
                swatch("cs-polden", 0xFACC15),
                swatch("cs-sumerki", 0x6366F1),
                swatch("cs-polnoch", 0x14213D),
                swatch("cs-rassvetnyy", 0x08B5C6),
                swatch("cs-dnevnoy", 0x08F7A1),
                swatch("cs-vecherniy", 0x874B04),
                swatch("cs-nochnoy", 0x292C62),
                swatch("cs-tihiy", 0xB5D6FD),
                swatch("cs-spokoynyy", 0xA7F3D0)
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
        if (colorId == null || colorId.isBlank()) {
            return Optional.empty();
        }
        String id = colorId.trim();
        for (Swatch swatch : swatches(theme)) {
            if (id.equals(swatch.id())) {
                return Optional.of(swatch);
            }
        }
        for (List<Swatch> list : BY_THEME.values()) {
            for (Swatch swatch : list) {
                if (id.equals(swatch.id())) {
                    return Optional.of(swatch);
                }
            }
        }
        // overflow / synthetic: x-h{hue}-…
        if (id.startsWith("x-h")) {
            try {
                int hue = Integer.parseInt(id.substring(3).split("-", 2)[0]);
                return Optional.of(fromHue(id, hue));
            } catch (Exception ignored) {
                return Optional.empty();
            }
        }
        return Optional.empty();
    }

    public static boolean isKnownTheme(String theme) {
        return BY_THEME.containsKey(normalize(theme));
    }

    /**
     * Pick a color id not present in {@code usedColorIds}. Prefers unused palette swatches
     * with maximin Lab distance; if palette exhausted, synthesizes a unique hue id.
     */
    public static String pickDistinct(String theme, List<String> usedColorIds, int randomIndex) {
        Set<String> used = new HashSet<>();
        if (usedColorIds != null) {
            for (String u : usedColorIds) {
                if (u != null && !u.isBlank()) {
                    used.add(u.trim());
                }
            }
        }
        List<Swatch> palette = swatches(theme);
        List<Swatch> free = new ArrayList<>();
        for (Swatch swatch : palette) {
            if (!used.contains(swatch.id())) {
                free.add(swatch);
            }
        }
        if (free.isEmpty()) {
            // Palette exhausted — still unique, never reuse an existing id.
            int hue = Math.floorMod(used.size() * 137 + randomIndex, 360);
            String id;
            int guard = 0;
            do {
                id = "x-h" + hue + "-" + Integer.toString(Math.floorMod(randomIndex + guard, 36 * 36), 36);
                hue = Math.floorMod(hue + 47, 360);
                guard++;
            } while (used.contains(id) && guard < 400);
            return id;
        }
        if (used.isEmpty()) {
            return free.get(Math.floorMod(randomIndex, free.size())).id();
        }
        List<double[]> usedLab = new ArrayList<>();
        for (String u : used) {
            find(theme, u).ifPresent(s -> usedLab.add(s.lab()));
        }
        if (usedLab.isEmpty()) {
            return free.get(Math.floorMod(randomIndex, free.size())).id();
        }
        Swatch best = free.get(0);
        double bestScore = -1;
        List<Swatch> tied = new ArrayList<>();
        for (Swatch candidate : free) {
            double[] lab = candidate.lab();
            double min = Double.POSITIVE_INFINITY;
            for (double[] other : usedLab) {
                min = Math.min(min, deltaE(lab, other));
            }
            if (min > bestScore + 0.01) {
                bestScore = min;
                best = candidate;
                tied.clear();
                tied.add(candidate);
            } else if (Math.abs(min - bestScore) <= 0.01) {
                tied.add(candidate);
            }
        }
        if (tied.size() > 1) {
            return tied.get(Math.floorMod(randomIndex, tied.size())).id();
        }
        return best.id();
    }

    /** Stable ordered assignment for a whole room (no duplicates). */
    public static List<String> assignUnique(String theme, int count, int shuffleSeed) {
        List<Swatch> palette = new ArrayList<>(swatches(theme));
        Collections.shuffle(palette, new java.util.Random(shuffleSeed));
        List<String> out = new ArrayList<>(count);
        List<String> used = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            String id = pickDistinct(theme, used, shuffleSeed + i * 31);
            out.add(id);
            used.add(id);
        }
        return out;
    }

    private static Swatch fromHue(String id, int hue) {
        double h = Math.floorMod(hue, 360) / 360.0;
        double s = 0.72;
        double l = 0.48;
        int[] rgb = hslToRgb(h, s, l);
        return new Swatch(id, rgb[0], rgb[1], rgb[2]);
    }

    private static int[] hslToRgb(double h, double s, double l) {
        double q = l < 0.5 ? l * (1 + s) : l + s - l * s;
        double p = 2 * l - q;
        double r = hue2rgb(p, q, h + 1.0 / 3);
        double g = hue2rgb(p, q, h);
        double b = hue2rgb(p, q, h - 1.0 / 3);
        return new int[]{
                (int) Math.round(r * 255),
                (int) Math.round(g * 255),
                (int) Math.round(b * 255)
        };
    }

    private static double hue2rgb(double p, double q, double t) {
        if (t < 0) t += 1;
        if (t > 1) t -= 1;
        if (t < 1.0 / 6) return p + (q - p) * 6 * t;
        if (t < 1.0 / 2) return q;
        if (t < 2.0 / 3) return p + (q - p) * (2.0 / 3 - t) * 6;
        return p;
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
