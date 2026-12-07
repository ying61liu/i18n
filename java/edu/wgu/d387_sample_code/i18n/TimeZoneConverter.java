package edu.wgu.d387_sample_code.i18n;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class TimeZoneConverter {

    public static final ZoneId ET = ZoneId.of("America/New_York");
    public static final ZoneId MT = ZoneId.of("America/Denver");
    public static final ZoneId UTC = ZoneId.of("UTC");

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    // B3a: converts a time from one zone to another (ET, MT, or UTC)
    public static LocalTime convert(LocalTime time, ZoneId from, ZoneId to) {
        ZonedDateTime source = ZonedDateTime.of(LocalDate.now(from), time, from);
        return source.withZoneSameInstant(to).toLocalTime();
    }

    // B3b: builds the message using the method above
    public static String getPresentationMessage() {
        LocalTime start = LocalTime.of(12, 0);

        String et = convert(start, ET, ET).format(FORMAT);
        String mt = convert(start, ET, MT).format(FORMAT);
        String utc = convert(start, ET, UTC).format(FORMAT);

        return "Join us for an online live presentation at the Landon Hotel: "
                + et + " ET, " + mt + " MT, " + utc + " UTC";
    }
}
