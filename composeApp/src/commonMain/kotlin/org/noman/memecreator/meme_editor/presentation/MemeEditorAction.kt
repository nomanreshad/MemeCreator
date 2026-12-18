package org.noman.memecreator.meme_editor.presentation

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.IntSize
import org.noman.memecreator.core.presentation.MemeTemplate

sealed interface MemeEditorAction {
    data object OnClickGoBack: MemeEditorAction
    data object OnConfirmLeaveWithoutSaving: MemeEditorAction
    data object OnDismissLeaveWithoutSaving: MemeEditorAction
    
    data class OnClickSaveMeme(val memeTemplate: MemeTemplate): MemeEditorAction
    data object OnTapOutsideSelectedText: MemeEditorAction
    
    data object OnClickAddText: MemeEditorAction
    data class OnSelectMemeText(val id: String): MemeEditorAction
    data class OnEditMemeText(val id: String): MemeEditorAction
    data class OnMemeTextChange(val id: String, val text: String): MemeEditorAction
    data class OnClickDeleteMemeText(val id: String): MemeEditorAction
    
    data class OnMemeTextTransformChange(
        val id: String,
        val offset: Offset,
        val rotation: Float,
        val scale: Float
    ): MemeEditorAction
    
    data class OnContainerSizeChange(val size: IntSize): MemeEditorAction
}