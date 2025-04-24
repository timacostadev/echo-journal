package com.acostim.echojournal.widget

import androidx.compose.runtime.Composable
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.ContentScale
import androidx.glance.layout.wrapContentSize
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import com.acostim.echojournal.MainActivity
import com.acostim.echojournal.core.presentation.R
import com.acostim.echojournal.utils.LAUNCH_VIA_WIDGET

@Composable
fun CreateRecordingWidgetUi() {
    Box(
        modifier = GlanceModifier.wrapContentSize().clickable(
            onClick = actionStartActivity<MainActivity>(
                parameters = actionParametersOf(
                    pairs = arrayOf(ActionParameters.Key<Boolean>(LAUNCH_VIA_WIDGET) to true)
                )
            )
        ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = GlanceModifier.wrapContentSize(),
            provider = ImageProvider(R.drawable.widget),
            contentScale = ContentScale.Crop,
            contentDescription = null
        )
    }
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview(widthDp = 200, heightDp = 150)
@Composable
fun PreviewCreateRecordingWidgetUi() {
    CreateRecordingWidgetUi()
}