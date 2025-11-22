package id.jabbar.nihongo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import id.jabbar.nihongo.data.model.AnalyzeResponse
import id.jabbar.nihongo.domain.AnalyzeUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val analyzeUseCase: AnalyzeUseCase) : ViewModel() {

    private val _analysisResult = MutableStateFlow<AnalyzeResponse?>(null)
    val analysisResult: StateFlow<AnalyzeResponse?> = _analysisResult

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun analyzeSentence(sentence: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // TODO: Call useCase and update UI state
                val result = analyzeUseCase.execute(sentence)
                _analysisResult.value = result
            } catch (e: Exception) {
                _error.value = "Gagal menganalisis kalimat. Coba lagi."
            } finally {
                _isLoading.value = false
            }
        }
    }
}
