package com.acostim.echojournal.core.data

import android.content.Context
import android.media.MediaMetadataRetriever
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.utils.formatToTime
import com.acostim.echojournal.utils.toFormattedDate
import kotlinx.datetime.Clock
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import java.io.File

class FileManagerImpl(
    private val context: Context
) : FileManager {

    private companion object {
        private const val RECORDINGS_FOLDER = "recordings"
        private const val AUDIO_EXTENSION = ".m4a"
        private const val AMPLITUDES_FILE_NAME = "amplitudes.txt"
    }

    override fun createAudioFile(): File {
        val folder = File(context.cacheDir, RECORDINGS_FOLDER)
        if (!folder.exists()) {
            folder.mkdirs()
        }

        return File(folder, "${Clock.System.now().toLocalDateTime(TimeZone.UTC).toFormattedDate()}$AUDIO_EXTENSION")
    }
    override fun getAudioFile(path: String): File = File(path)

    override fun deleteAudioFile(path: String): Boolean {
        val file = getAudioFile(path)

        return if (file.exists()) {
            file.delete()
        } else {
            false
        }
    }

    override fun createAmplitudesFile(amplitudes: List<Float>) {
        val file = File(context.cacheDir, AMPLITUDES_FILE_NAME)
        file.writeText(amplitudes.joinToString(","))
    }

    override fun getAmplitudes(): List<Float> {
        val file = File(context.cacheDir, AMPLITUDES_FILE_NAME)

        val amplitudes = file.readText().split(",").mapNotNull { it.takeIf { it.isNotEmpty() }?.trim()?.toFloat() }

        return amplitudes
    }

    override fun getTotalDuration(path: String): Long {
        val mediaMetadataRetrieve =
            MediaMetadataRetriever().apply {
                setDataSource(path)
            }

        val duration =
            mediaMetadataRetrieve.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
        mediaMetadataRetrieve.release()
        return duration?.toLongOrNull() ?: 0L
    }
}
