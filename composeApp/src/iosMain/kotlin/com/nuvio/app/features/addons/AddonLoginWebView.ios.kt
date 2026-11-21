package com.nuvio.app.features.addons

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler

@Composable
actual fun AddonLoginWebView(
    modifier: Modifier,
    url: String,
    title: String,
    onClose: () -> Unit,
) {
    val uriHandler = LocalUriHandler.current
    LaunchedEffect(url) {
        runCatching { uriHandler.openUri(url) }
        onClose()
    }
}
