package com.nt.service;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class DateService {
    public String getDayOfWeek() {
        return LocalDate.now()
                        .getDayOfWeek()
                        .getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }
}
