# Etesian Calendar

A calendar app for Android in a look inspired by the Nokia N9. It is the Calendar app of the
[Etesian](https://github.com/Etesian-design) ROM, and it also installs on any phone with Android 13 or later, beside
the calendar app the phone came with. Both show the same events: they are the phone's own.

It is [Etar](https://github.com/Etar-Group/Etar-Calendar), as
[LineageOS](https://github.com/LineageOS/android_packages_apps_Etar) ships it, with Etesian's changes on top. This
repository holds those changes as patches, and the build that fetches upstream, applies them and makes the app. It
holds no copy of upstream.

## Features

- Month, week, day and agenda views, and search
- The calendars of every account on the phone, and offline calendars that stay on the phone
- Adding, editing and deleting events, with repeats, guests, reminders and time zones
- Reminders with snooze
- Opens calendar files (.ics) and shares events as one
- Home screen widgets: agenda, week and month
- A smart feature for the AI workspace of [Etesian Messaging](https://github.com/Etesian-design/messaging): agents you
  add it for can read the events you show and find free time, and prepare a new event. You open that event in the editor
  and save it yourself. No agent sees who is invited, and only Etesian's own apps can ask

## Using it on a phone that is not Etesian

- Download the latest `EtesianCalendar-<version>.apk` from
  [Releases](https://github.com/Etesian-design/calendar/releases) and open it. Each release lists the APK's SHA-256.
- Open the app and allow the calendar and notifications. It then asks to run in the background without limits, which
  keeps reminders on time.
- The phone has no account with a calendar? Choose Settings, then "Add offline calendar".
- Your phone's own calendar app keeps reminding you too. To be reminded once, turn off the notifications of one of the
  two.
- When another app opens an event or adds one, Android asks which calendar app to use.
- The app is always light. On Etesian it follows the background chosen for apps.

## Building

You need a JDK (21), the Android SDK and git.

```
tools/fetch.sh                      # upstream at the commit of upstream.lock, patched, into work/
./gradlew :app:assembleDebug        # app/build/outputs/apk/debug/
```

Etesian's shared UI libraries come from GitHub Packages, which wants a token even for public packages: set
`GITHUB_PACKAGES_TOKEN` (a classic token with `read:packages`). Or put a checkout of
[android-ui](https://github.com/Etesian-design/android-ui) beside this one (`../etesian-android-ui`, or
`-PuiDir=<folder>`) and its sources are built instead.

## What is where

| | |
|---|---|
| `upstream.lock` | The upstream source and the commit it is taken at |
| `patches/etar/` | The changes, applied in file-name order. `0xxx` are Etesian's, for the ROM too. `1xxx-standalone-*` are needed only for the app outside the ROM |
| `tools/fetch.sh` | Fetches the source into `work/` and applies the patches. `--check` only says whether every patch applies |
| `tools/regen.sh` | Writes one patch again from the files in `work/` |
| `app/` | The build of the app and its tests. The source is in `work/` |

## Changing the app

Run `tools/fetch.sh`, change the files in `work/etar`, and save the change as a patch:
`tools/regen.sh etar <number>-<name>.patch` writes that patch as the difference between the patches before it and
`work/etar` without the patches after it. A new file name makes a new patch. `tools/fetch.sh` puts `work/` back to
upstream plus the patches each time it runs: a change that is not in a patch is lost.

The unit tests are in `app/src/test`: `./gradlew :app:testDebugUnitTest`.

To move to a newer upstream, change the commit in `upstream.lock` and run `tools/fetch.sh`. It stops at the first
patch that no longer applies.

## The smart feature

`work/etar/app/src/main/java/com/android/calendar/smart` answers Messaging's agents. How apps and Messaging speak is
written in Messaging's
[docs/smart-features.md](https://github.com/Etesian-design/messaging/blob/main/docs/smart-features.md). Calendar answers
an app signed with its own key, and on the ROM the system's Messaging; nobody else.

## Commits

[Conventional Commits](https://www.conventionalcommits.org), checked by a git hook after `npm install` and by CI.
`feat` and `fix` commits make a release.

## Licence

AGPL-3.0-only with additional terms for the build and scripts; the patches are under the licence of the code they
change (GPL-3.0). See `LICENSE`, `ADDITIONAL-TERMS.md`, `NOTICE` and `TRADEMARKS.md`.
