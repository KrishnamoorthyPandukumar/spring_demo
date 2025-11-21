package com.newtglobal.demo.spring.common.utils;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Locale;

public class DateUtils {

    public static Date parseDate(String date, DateTimeFormatter formatter) {
        Instant instant = LocalDate.parse(date, formatter).atStartOfDay(ZoneId.systemDefault()).toInstant();
        return Date.from(instant);
    }

    public static Locale getSupportedLocale() {
        return Locale.US;
    }

    public static Long getDateDiffCount(Date fromDate,Date toDate){
        return ChronoUnit.DAYS.between(fromDate.toInstant(), toDate.toInstant());
    }

}
