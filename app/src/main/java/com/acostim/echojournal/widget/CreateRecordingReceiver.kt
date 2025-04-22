package com.acostim.echojournal.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.ContentScale
import androidx.glance.layout.wrapContentSize
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import com.acostim.echojournal.MainActivity

class CreateRecordingReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = CreateRecordingWidget()
}

class CreateRecordingWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        provideContent {
            CreateRecordingWidgetUi()
        }
    }
}

@Composable
fun CreateRecordingWidgetUi() {
    Box(
        modifier = GlanceModifier.wrapContentSize().clickable(actionStartActivity<MainActivity>()),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = GlanceModifier.wrapContentSize(),
            provider = ImageProvider(com.acostim.echojournal.core.presentation.R.drawable.widget),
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