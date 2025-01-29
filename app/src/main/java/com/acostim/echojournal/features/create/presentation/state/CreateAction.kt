package com.acostim.echojournal.features.create.presentation.state

sealed interface CreateAction {
    data object PlayAudio: CreateAction
    data class UpdateTitle(val text: String): CreateAction
}