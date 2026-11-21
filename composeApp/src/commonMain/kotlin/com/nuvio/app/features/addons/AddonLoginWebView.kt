package com.nuvio.app.features.addons

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/** Opens an add-on's configuration/login page inside the app. */
@Composable
expect fun AddonLoginWebView(
    modifier: Modifier = Modifier,
    url: String,
    title: String,
    onClose: () -> Unit,
)
