package id.jabbar.nihongo.domain

import id.jabbar.nihongo.data.model.AnalyzeResponse
import id.jabbar.nihongo.data.repository.NihongoRepository

class AnalyzeUseCase(private val repository: NihongoRepository) {
    suspend fun execute(sentence: String): AnalyzeResponse {
        return repository.analyzeSentence(sentence)
    }
}
