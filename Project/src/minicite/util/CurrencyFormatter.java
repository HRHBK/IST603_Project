package minicite.util;

import java.util.Locale;

public class CurrencyFormatter {

    // turns 3200 into "3,200 FCFA"
    public static String format(double amount) {
        return String.format(Locale.US, "%,.0f FCFA", amount);
    }
}