package utils;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyUtil {

    public static String formatRupiah(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(
            Locale.of("id", "ID")
        );

        formatter.setMaximumFractionDigits(0);
        formatter.setMinimumFractionDigits(0);

        return formatter.format(amount);
    }
}