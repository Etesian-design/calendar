// SPDX-License-Identifier: GPL-3.0-only
package com.android.calendar;

import static android.Manifest.permission.POST_NOTIFICATIONS;
import static android.Manifest.permission.READ_CALENDAR;
import static android.Manifest.permission.WRITE_CALENDAR;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import java.util.List;
import java.util.Set;

public class CalendarPermissionsTest {
    private static List<String> missingWith(String... granted) {
        return CalendarPermissions.missing(Set.of(granted)::contains);
    }

    @Test
    public void everythingIsAskedForAtOnceOnAPhoneThatNeverStartedTheApp() {
        assertEquals(List.of(WRITE_CALENDAR, READ_CALENDAR, POST_NOTIFICATIONS), missingWith());
    }

    @Test
    public void nothingIsAskedForWithTheCalendar() {
        assertEquals(List.of(), missingWith(READ_CALENDAR, WRITE_CALENDAR, POST_NOTIFICATIONS));
    }

    @Test
    public void refusedNotificationsDoNotStandBeforeAnEvent() {
        assertEquals(List.of(), missingWith(READ_CALENDAR, WRITE_CALENDAR));
    }

    @Test
    public void onlyWhatIsMissingIsAskedFor() {
        assertEquals(List.of(WRITE_CALENDAR), missingWith(READ_CALENDAR, POST_NOTIFICATIONS));
    }
}
