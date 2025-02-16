package com.acostim.echojournal.core.data

import android.media.MediaMetadataRetriever
import com.acostim.echojournal.core.domain.FileManager
import java.io.File

class AudioFileManager : FileManager {
    override fun getAudioFile(path: String): File = File(path)

    override fun deleteAudioFile(path: String): Boolean {
        val file = getAudioFile(path)

        return if (file.exists()) {
            file.delete()
        } else {
            false
        }
    }

    override fun getTotalDuration(path: String): Long {
        val mediaMetadataRetrieve =
            MediaMetadataRetriever().apply {
                setDataSource(path)
            }

        val duration =
            mediaMetadataRetrieve.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)
        mediaMetadataRetrieve.release()
        return duration?.toLongOrNull() ?: 0
    }
}
