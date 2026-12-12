package com.kevinfreyap.data.mapper

import com.kevinfreyap.data.source.remote.firebase.NotificationFirestore
import com.kevinfreyap.domain.model.NotificationPreferences

fun NotificationPreferences.toFirestore(): NotificationFirestore =
    NotificationFirestore(
        masterNotification = isMasterEnabled,
        weeklyNotification = isWeeklyEnabled,
        dailyNotification = isDailyEnabled,
        selectedHour = reminderHour,
        selectedMinute = reminderMinute,
    )