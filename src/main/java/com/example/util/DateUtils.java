package com.example.util;

import java.util.Calendar;
import java.util.Date;

public class DateUtils {
    private DateUtils(){}
    public static Date addHours(Date date, int hours) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.HOUR_OF_DAY, hours);
        return calendar.getTime();
    }
}
