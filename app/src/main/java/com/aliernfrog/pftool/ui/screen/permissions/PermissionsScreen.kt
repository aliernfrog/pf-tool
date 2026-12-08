package com.aliernfrog.pftool.ui.screen.permissions

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import com.aliernfrog.pftool.SettingsConstant
import com.aliernfrog.pftool.ui.component.SettingsButton
import com.aliernfrog.pftool.util.AppSettingsDestination
import com.aliernfrog.pftool.util.staticutil.GeneralUtil
import io.github.aliernfrog.pftool_shared.data.PermissionData
import io.github.aliernfrog.pftool_shared.ui.screen.permissions.PermissionsScreen
import io.github.aliernfrog.shared.ui.screen.settings.SettingsDestination

@Composable
fun PermissionsScreen(
    vararg permissionsData: PermissionData,
    title: String,
    onNavigateRequest: (Any) -> Unit,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current

    PermissionsScreen(
        permissionsData = permissionsData,
        title = title,
        supportLinks = SettingsConstant.supportLinks,
        onRestartAppRequest = {
            GeneralUtil.restartApp(context, withModules = true)
        },
        onNavigateStorageSettingsRequest = {
            onNavigateRequest(AppSettingsDestination.storage)
        },
        settingsButton = {
            SettingsButton {
                onNavigateRequest(SettingsDestination.root)
            }
        },
        content = content
    )
}