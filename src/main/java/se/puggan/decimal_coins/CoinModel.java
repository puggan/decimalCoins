package se.puggan.decimal_coins;

import java.util.List;

/** The coin_model setting: which textures the coins use. Set per world by the server and sent to the players. */
public final class CoinModel {
    public static final String ARABIC = "arabic";
    public static final String BLANK = "blank";
    public static final String ROMAN = "roman";
    public static final List<String> MODES = List.of(ARABIC, BLANK, ROMAN);

    private CoinModel() {
    }

    public static String valid(String mode) {
        return MODES.contains(mode) ? mode : ARABIC;
    }
}
