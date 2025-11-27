package com.finansee.util;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class FormatUtil {
    private static final NumberFormat IDR_FORMAT = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm");

    public static String formatRupiah(double amount) {
        return IDR_FORMAT.format(amount);
    }

    public static String formatDate(LocalDateTime date) {
        if (date == null) return "";
        return date.format(DATE_FORMAT);
    }
}