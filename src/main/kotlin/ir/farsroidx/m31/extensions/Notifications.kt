@file:Suppress("unused")

package ir.farsroidx.m31.extensions

import com.intellij.notification.Notification
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.project.Project
import ir.farsroidx.m31.AndromedaPlugin

fun Project?.infoNotification(content: String, callback: Notification.() -> Unit = {}) {
    NotificationGroupManager.getInstance()
        .getNotificationGroup(AndromedaPlugin.NOTIFICATION_INFO_CHANNEL)
        .createNotification("Andromeda", content, NotificationType.INFORMATION)
        .apply(callback)
        .notify(this)
}

fun Project?.warningNotification(content: String, callback: Notification.() -> Unit = {}) {
    NotificationGroupManager.getInstance()
        .getNotificationGroup(AndromedaPlugin.NOTIFICATION_WANING_CHANNEL)
        .createNotification("Andromeda", content, NotificationType.WARNING)
        .apply(callback)
        .notify(this)
}

fun Project?.errorNotification(content: String, callback: Notification.() -> Unit = {}) {
    NotificationGroupManager.getInstance()
        .getNotificationGroup(AndromedaPlugin.NOTIFICATION_ERROR_CHANNEL)
        .createNotification("Andromeda", content, NotificationType.ERROR)
        .apply(callback)
        .notify(this)
}

fun Project?.updateNotification(content: String, callback: Notification.() -> Unit = {}) {
    NotificationGroupManager.getInstance()
        .getNotificationGroup(AndromedaPlugin.NOTIFICATION_UPDATE_CHANNEL)
        .createNotification("Andromeda", content, NotificationType.IDE_UPDATE)
        .apply(callback)
        .notify(this)
}