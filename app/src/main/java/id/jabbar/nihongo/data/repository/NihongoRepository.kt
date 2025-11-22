package id.jabbar.nihongo.data.repository

import id.jabbar.nihongo.data.api.ApiService
import id.jabbar.nihongo.data.model.AnalyzeRequest
import id.jabbar.nihongo.data.model.AnalyzeResponse

class NihongoRepository(private val apiService: ApiService) {

    // TODO: Implement analyzeSentence() using Retrofit
    suspend fun analyzeSentence(sentence: String): AnalyzeResponse {
        return apiService.analyzeSentence(AnalyzeRequest(sentence))
    }
}
