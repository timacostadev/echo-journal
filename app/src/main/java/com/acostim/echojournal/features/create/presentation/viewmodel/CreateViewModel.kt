package com.acostim.echojournal.features.create.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acostim.echojournal.R
import com.acostim.echojournal.core.domain.FileManager
import com.acostim.echojournal.core.domain.JournalEntry
import com.acostim.echojournal.core.domain.JournalMediaPlayer
import com.acostim.echojournal.core.domain.JournalRepository
import com.acostim.echojournal.core.domain.MoodType
import com.acostim.echojournal.core.domain.Topic
import com.acostim.echojournal.core.useCase.GetAmplitudes
import com.acostim.echojournal.features.create.domain.MoodChoice
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.datetime.Clock
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import org.koin.androidx.compose.get

class CreateViewModel(
    private val journalMediaPlayer: JournalMediaPlayer,
    private val getAmplitudes: GetAmplitudes,
    private val fileManager: FileManager,
    private val repository: JournalRepository,
) : ViewModel() {
    private val _uiState: MutableStateFlow<CreateUiState> = MutableStateFlow(CreateUiState())
    val uiState: StateFlow<CreateUiState> = _uiState.asStateFlow()

    private val _events = Channel<CreateEvent>()
    val events = _events.receiveAsFlow()

    private var draftFilePath: String? = null

    private val availableMoods = listOf(
        MoodType.STRESSED to R.string.stressed,
        MoodType.SAD to R.string.sad,
        MoodType.NEUTRAL to R.string.neutral,
        MoodType.PEACEFUL to R.string.peaceful,
        MoodType.EXCITED to R.string.excited
    ).map { (type, title) ->
        MoodChoice(
            type = type,
            offImage = getOffImage(type),
            onImage = getOnImage(type),
            title = title
        )
    }

    fun initialize(arg: String) {
        onArgumentReceived(arg)
        loadAudioFileDuration()
        loadAmplitudes()
        observeElapsedPlayingTime()
        observeTopics()
        observeMoods()
    }

    private fun onArgumentReceived(arg: String) {
        draftFilePath = arg
    }

    private fun loadAmplitudes() {
        val amplitudes = getAmplitudes()

        _uiState.update { it.copy(amplitudes = amplitudes) }
    }

    private fun observeElapsedPlayingTime() {
        journalMediaPlayer.elapsedTimeFlow.onEach { elapsedTime ->
            println("TIMM - $elapsedTime")
            _uiState.update {
                it.copy(elapsedTime = elapsedTime)
            }
        }.launchIn(viewModelScope)
    }

    private fun observeTopics() {
        repository.topics.onEach { topics ->
            _uiState.update {
                it.copy(allTopics = topics)
            }
        }.launchIn(viewModelScope)
    }

    private fun observeMoods() {
        _uiState.update {
            it.copy(
                availableMoods = availableMoods,
            )
        }
    }

    private fun loadAudioFileDuration() {
        viewModelScope.launch {
            draftFilePath?.let { path ->
                val duration = fileManager.getTotalDuration(path)
                _uiState.update { it.copy(totalDuration = duration) }
            }
        }
    }

    fun onAction(action: CreateAction) {
        when (action) {
            is CreateAction.OnMoodSelection -> updateMoodSelection(action.isVisible)
            is CreateAction.OnSelectedMood -> _uiState.update { it.copy(selectedMood = action.mood) }
            CreateAction.OnConfirmMood -> _uiState.update { it.copy(isMoodSelectorVisible = false) }
            is CreateAction.UpdateTitle -> _uiState.update { it.copy(title = action.text) }
            is CreateAction.PlayAudio -> play()
            is CreateAction.PauseAudio -> pause()
            is CreateAction.UpdateNewTopicName -> _uiState.update { it.copy(newTopicName = action.topicName) }
            is CreateAction.AddNewTopicToSelection -> addNewTopic(action.topic)
            is CreateAction.AddNewTopicToDatabase -> addNewTopicToDatabase(action.topicName)
            is CreateAction.DeleteTopic -> deleteTopic(action.topic)
            is CreateAction.UpdateDescription -> _uiState.update { it.copy(description = action.description) }
            is CreateAction.OnShowExitDialog -> _uiState.update { it.copy(shouldShowExitDialog = action.show) }
            is CreateAction.OnExitScreen -> exitScreen()
            is CreateAction.OnSaveMoodEntry -> saveJournalEntry()
        }
    }

    private fun updateMoodSelection(isVisible: Boolean) {
        _uiState.update {
            it.copy(
                newTopicName = "",
                isMoodSelectorVisible = isVisible,
                selectedMood = if (!isVisible) null else it.selectedMood
            )
        }
    }

    private fun play() {
        viewModelScope.launch {
            draftFilePath?.let {
                _uiState.update { it.copy(isPlaying = true) }
                journalMediaPlayer.play(it) { resetPlayingState() }
            }
        }
    }

    private fun pause() {
        journalMediaPlayer.pause()
        _uiState.update { it.copy(isPlaying = false) }
    }

    private fun resetPlayingState() {
        _uiState.update { it.copy(isPlaying = false) }
    }

    private fun addNewTopic(topic: Topic) {
        _uiState.update {
            it.copy(
                newTopicName = "",
                selectedTopics = it.selectedTopics + topic
            )
        }
    }

    private fun addNewTopicToDatabase(topicName: String) {
        viewModelScope.launch {
            val topic = Topic(name = topicName)
            repository.addTopic(topic)
            addNewTopic(topic)
        }
    }

    private fun deleteTopic(topic: Topic) {
        viewModelScope.launch {
            repository.deleteTopic(topic)
            repository.topics.collect { topics ->
                _uiState.update {
                    it.copy(selectedTopics = it.selectedTopics.filter { topic ->
                        topic in topics
                    })
                }
            }
        }
    }

    private fun exitScreen() {
        viewModelScope.launch {
            _uiState.update { it.copy(shouldShowExitDialog = false) }

            draftFilePath?.let { id ->
                repository.getJournalEntryById(id)?.let { entry ->
                    repository.deleteJournalEntry(entry)
                }
            }

            _events.send(CreateEvent.OnNavigateBack)
        }
    }

    private fun saveJournalEntry() {
        viewModelScope.launch {
            if (validateInputs()) {
                draftFilePath?.let {
                    repository.addEntry(
                        JournalEntry(
                            path = it,
                            title = _uiState.value.title,
                            description = _uiState.value.description,
                            mood = _uiState.value.selectedMood!!.type,
                            topics = _uiState.value.allTopics,
                            createdAt = Clock.System.now().toLocalDateTime(TimeZone.UTC),
                            amplitudes = listOf(1),
                            duration = fileManager.getTotalDuration(it)
                        )
                    )
                } //TODO:
                _events.send(CreateEvent.OnNavigateToTopics)
            }
        }
    }

    private fun validateInputs(): Boolean = with(_uiState.value) {
        title.isNotBlank() && description.isNotBlank() && selectedMood?.type != null && allTopics.isNotEmpty()
    }

    private fun getOffImage(type: MoodType): Int = when (type) {
        MoodType.STRESSED -> R.drawable.mood_stressed_active_off
        MoodType.SAD -> R.drawable.mood_sad_active_off
        MoodType.NEUTRAL -> R.drawable.mood_neutral_active_off
        MoodType.PEACEFUL -> R.drawable.mood_peaceful_active_off
        MoodType.EXCITED -> R.drawable.mood_excited_off
    }

    private fun getOnImage(type: MoodType): Int = when (type) {
        MoodType.STRESSED -> R.drawable.mood_stressed_active_on
        MoodType.SAD -> R.drawable.mood_sad_active_on
        MoodType.NEUTRAL -> R.drawable.mood_neutral_active_on
        MoodType.PEACEFUL -> R.drawable.mood_peaceful_active_on
        MoodType.EXCITED -> R.drawable.mood_excited_active_on
    }
}

data class CreateUiState(
    val title: String = "",
    val elapsedTime: Long = 0L,
    val totalDuration: Long = 0L,
    val selectedTopics: List<Topic> = emptyList(),
    val allTopics: List<Topic> = emptyList(),
    val newTopicName: String = "",
    val isPlaying: Boolean = false,
    val amplitudes: List<Float> = emptyList(),
    val description: String = "",
    val isMoodSelectorVisible: Boolean = false,
    val availableMoods: List<MoodChoice> = emptyList(),
    val selectedMood: MoodChoice? = null,
    val shouldShowExitDialog: Boolean = false
)

sealed interface CreateEvent {
    data object OnNavigateBack : CreateEvent
    data object OnNavigateToTopics : CreateEvent
}

sealed interface CreateAction {
    data object PlayAudio : CreateAction
    data object PauseAudio : CreateAction
    data class UpdateTitle(val text: String) : CreateAction
    data class UpdateNewTopicName(val topicName: String) : CreateAction
    data class AddNewTopicToSelection(val topic: Topic) : CreateAction
    data class AddNewTopicToDatabase(val topicName: String) : CreateAction
    data class DeleteTopic(val topic: Topic) : CreateAction
    data class UpdateDescription(val description: String) : CreateAction
    data class OnMoodSelection(val isVisible: Boolean) : CreateAction
    data class OnSelectedMood(val mood: MoodChoice) : CreateAction
    data object OnConfirmMood : CreateAction
    data object OnSaveMoodEntry : CreateAction
    data class OnShowExitDialog(val show: Boolean) : CreateAction
    data object OnExitScreen : CreateAction
}
