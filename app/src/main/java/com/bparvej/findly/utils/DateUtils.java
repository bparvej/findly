package com.bparvej.findly.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class DateUtils {

    private static final String DATE_FORMAT = "yyyy-MM-dd";

    public static String getTodayDateKey() {
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.US);
        return sdf.format(new Date());
    }

    public static long getDayDifference(String startDateKey, String endDateKey) {
        if (startDateKey == null || startDateKey.isEmpty() || endDateKey == null || endDateKey.isEmpty()) {
            return -1;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT, Locale.US);
            Date date1 = sdf.parse(startDateKey);
            Date date2 = sdf.parse(endDateKey);
            if (date1 == null || date2 == null) return -1;
            long diffInMillis = date2.getTime() - date1.getTime();
            return TimeUnit.DAYS.convert(diffInMillis, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            return -1;
        }
    }
}
