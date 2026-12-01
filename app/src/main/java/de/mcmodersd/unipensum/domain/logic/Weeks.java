package de.mcmodersd.unipensum.domain.logic;

import static java.time.DayOfWeek.*;
import static java.time.temporal.IsoFields.WEEK_OF_WEEK_BASED_YEAR;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;

/** Maps pager positions to weeks: position 0 is the week of {@link #ANCHOR}, one position per week. */
public final class Weeks {

    /** The first and the last day the app shows, which are also the limits of the date pickers. */
    public static final LocalDate FIRST_DAY = LocalDate.of(1970, 1, 1);
    public static final LocalDate LAST_DAY = LocalDate.of(2100, 12, 31);

    /** The Monday of the week of {@link #FIRST_DAY}. */
    public static final LocalDate ANCHOR = FIRST_DAY.with(TemporalAdjusters.previousOrSame(MONDAY));

    /** One page for every week up to the one of {@link #LAST_DAY}. */
    public static final int PAGE_COUNT = positionOf(LAST_DAY) + 1;

    private Weeks() { }

    public static LocalDate mondayOf(int position) {
        return ANCHOR.plusWeeks(position);
    }

    /** Position of the week containing {@code day}; negative before the anchor. */
    public static int positionOf(LocalDate day) {
        return (int) Math.floorDiv(ChronoUnit.DAYS.between(ANCHOR, day), 7L);
    }

    /** The current week, or the coming one on Saturday and Sunday, which the app does not show. */
    public static int initialPosition(LocalDate today) {
        var weekend = today.getDayOfWeek() == SATURDAY || today.getDayOfWeek() == SUNDAY;
        var position = positionOf(today) + (weekend ? 1 : 0);
        return Math.max(0, Math.min(PAGE_COUNT - 1, position));
    }

    public static int isoWeekNumber(LocalDate monday) {
        return monday.get(WEEK_OF_WEEK_BASED_YEAR);
    }
}