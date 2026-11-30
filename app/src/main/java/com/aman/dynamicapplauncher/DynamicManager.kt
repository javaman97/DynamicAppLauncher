package com.aman.dynamicapplauncher

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.annotation.RequiresApi

class DynamicIconManager(
    private val context: Context
) {

    private val packageManager = context.packageManager

    fun changeIcon(theme: IconTheme) {
        val aliases = mapOf(
            IconTheme.DEFAULT to ".DefaultIcon",
            IconTheme.STREAK_1 to ".Streak1Icon",
            IconTheme.STREAK_3 to ".Streak3Icon",
            IconTheme.STREAK_7 to ".Streak7Icon"
        )

        val selected = aliases[theme] ?: return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            TiramisuHelper.changeIcon(packageManager, context.packageName, aliases.values.toList(), selected)
        } else {
            // Enable selected alias first, then disable others.
            // Avoid temporarily having no launcher component.
            packageManager.setComponentEnabledSetting(
                ComponentName(context.packageName, context.packageName + selected),
                PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                PackageManager.DONT_KILL_APP
            )

            aliases.values.filter { it != selected }.forEach { alias ->
                packageManager.setComponentEnabledSetting(
                    ComponentName(context.packageName, context.packageName + alias),
                    PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                    PackageManager.DONT_KILL_APP
                )
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private object TiramisuHelper {
        fun changeIcon(
            packageManager: PackageManager,
            packageName: String,
            aliases: List<String>,
            selected: String
        ) {
            val settings = aliases.map { alias ->
                val component = ComponentName(packageName, packageName + alias)
                PackageManager.ComponentEnabledSetting(
                    component,
                    if (alias == selected)
                        PackageManager.COMPONENT_ENABLED_STATE_ENABLED
                    else
                        PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                    PackageManager.DONT_KILL_APP
                )
            }
            packageManager.setComponentEnabledSettings(settings)
        }
    }
}