// SPDX-License-Identifier: GPL-3.0-only
package com.android.calendar.alerts;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import android.content.Intent;
import android.provider.CalendarContract;

import org.junit.Test;

public class ReminderActionsTest {
    @Test
    public void aSnoozedReminderComesBackWhetherOrNotTheStorageAnnouncesReminders() {
        assertTrue(ReminderActions.updatesReminders(ReminderActions.SNOOZED_REMINDER, true));
        assertTrue(ReminderActions.updatesReminders(ReminderActions.SNOOZED_REMINDER, false));
    }

    @Test
    public void theAppsOwnAlarmCountsOnlyWhileTheStorageAnnouncesNothing() {
        assertTrue(ReminderActions.updatesReminders(AlertReceiver.EVENT_REMINDER_APP_ACTION, false));
        assertFalse(ReminderActions.updatesReminders(AlertReceiver.EVENT_REMINDER_APP_ACTION, true));
    }

    @Test
    public void theSystemsAnnouncementsAlwaysCount() {
        for (String action : new String[] {CalendarContract.ACTION_EVENT_REMINDER,
                Intent.ACTION_PROVIDER_CHANGED, Intent.ACTION_LOCALE_CHANGED}) {
            assertTrue(action, ReminderActions.updatesReminders(action, true));
            assertTrue(action, ReminderActions.updatesReminders(action, false));
        }
    }

    @Test
    public void actionsWithWorkOfTheirOwnAreLeftToIt() {
        for (String action : new String[] {Intent.ACTION_TIME_CHANGED, Intent.ACTION_BOOT_COMPLETED,
                AlertReceiver.ACTION_DISMISS_OLD_REMINDERS, "unknown"}) {
            assertFalse(action, ReminderActions.updatesReminders(action, false));
        }
    }
}
