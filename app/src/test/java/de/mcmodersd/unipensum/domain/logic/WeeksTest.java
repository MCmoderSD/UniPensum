package de.mcmodersd.unipensum.domain.logic;

import static de.mcmodersd.unipensum.domain.logic.Weeks.*;
import static java.time.DayOfWeek.*;
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.time.LocalDate;

public class WeeksTest {

    @Test
    public void anchor_isAMonday() {
        assertEquals(MONDAY, ANCHOR.getDayOfWeek());
    }

    @Test
    public void thePages_reachFrom1970ToTheEndOf2100() {
        // 1 January 1970 is a Thursday, so the first page starts in the old year.
        assertEquals(LocalDate.of(1969, 12, 29), Weeks.mondayOf(0));
        assertEquals(0, Weeks.positionOf(FIRST_DAY));
        assertEquals(LocalDate.of(2100, 12, 27), Weeks.mondayOf(PAGE_COUNT - 1));
        assertEquals(PAGE_COUNT - 1, Weeks.positionOf(LAST_DAY));
    }

    @Test
    public void mondayOfAndPositionOf_areInverse() {
        for (var position : new int[]{0, 1, 300, PAGE_COUNT - 1}) {
            var monday = Weeks.mondayOf(position);
            assertEquals(MONDAY, monday.getDayOfWeek());
            assertEquals(position, Weeks.positionOf(monday));
            assertEquals(position, Weeks.positionOf(monday.plusDays(6)));
            assertEquals(position + 1, Weeks.positionOf(monday.plusDays(7)));
        }
    }

    @Test
    public void positionBeforeTheAnchor_isNegative() {
        assertEquals(-1, Weeks.positionOf(LocalDate.of(1969, 12, 28)));
    }

    @Test
    public void initialPosition_onAWeekday_isTheCurrentWeek() {
        var wednesday = LocalDate.of(2026, 10, 7);
        assertEquals(Weeks.positionOf(wednesday), Weeks.initialPosition(wednesday));
    }

    @Test
    public void initialPosition_onTheWeekend_isTheComingWeek() {
        var sunday = LocalDate.of(2026, 10, 4);
        var nextMonday = LocalDate.of(2026, 10, 5);
        assertEquals(Weeks.positionOf(nextMonday), Weeks.initialPosition(sunday));
        assertEquals(Weeks.positionOf(nextMonday), Weeks.initialPosition(LocalDate.of(2026, 10, 3)));
    }

    @Test
    public void initialPosition_isClampedToThePagerRange() {
        assertEquals(0, Weeks.initialPosition(LocalDate.of(1960, 1, 1)));
        assertEquals(PAGE_COUNT - 1, Weeks.initialPosition(LocalDate.of(2200, 1, 1)));
    }

    @Test
    public void isoWeekNumber() {
        assertEquals(41, Weeks.isoWeekNumber(LocalDate.of(2026, 10, 5)));
        assertEquals(1, Weeks.isoWeekNumber(LocalDate.of(2025, 12, 29)));
    }
}