//when passcode prompt should cover screen, and an exception window

package io.github.zaidbt.tether.protection

import android.os.SystemClock

// Short window where our own activation flow may open the admin screen unguarded
//Because Android's system Device Admin screen contains "DeviceAdmin" in its class name, a screen/guard check could mistake your own activation step for an unauthorized attempt to tamper with protection and pop up a passcode/block in front of it
object AdminGuard {
    private var allowUntil = 0L // elapsedRealtime

    fun allowFor(ms: Long) { allowUntil = SystemClock.elapsedRealtime() + ms }  //starts the window
    fun isAllowed() = SystemClock.elapsedRealtime() < allowUntil  //is still opened?
}

// Decides which system screens need the passcode
object ScreenGuard {

    // Settings-like apps (stock Android and Xiaomi)
    //package names of the system screens we care about
    private val systemPkgs = listOf("settings", "securitycenter", "packageinstaller", "permissioncontroller")


    // Class-name hints for device admin pages and uninstall dialogs
    //lists snippets found in the class names of the protected pages
    private val classHints = listOf("DeviceAdmin", "Uninstall")

    fun isSystemScreen(pkg: String) = systemPkgs.any { pkg.contains(it, ignoreCase = true) }  //true if package name contains any of those snippets

    // Protected = a system screen that is an admin/uninstall page, or whose title mentions our app name
    fun isProtected(pkg: String, cls: String, title: String, appName: String): Boolean {
        if (!isSystemScreen(pkg)) return false
        return classHints.any { cls.contains(it, ignoreCase = true) } ||
                title.contains(appName, ignoreCase = true)
    }
}