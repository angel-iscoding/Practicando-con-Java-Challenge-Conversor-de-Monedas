package Utilities;

import java.text.NumberFormat;
import java.util.Locale;

public class CurrencyFormatter {
    private static final NumberFormat formatter = NumberFormat.getInstance(Locale.US);

    public static String format(double amount) {
        return formatter.format(amount);
    }

    public static String format(double amount, Locale locate) {
        return NumberFormat.getInstance(locate).format(amount);
    }
}
