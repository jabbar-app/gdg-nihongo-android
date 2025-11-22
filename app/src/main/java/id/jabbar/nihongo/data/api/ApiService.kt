package id.jabbar.nihongo.data.api

import id.jabbar.nihongo.data.model.AnalyzeRequest
import id.jabbar.nihongo.data.model.AnalyzeResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("analyze")
    suspend fun analyzeSentence(@Body request: AnalyzeRequest): AnalyzeResponse
}
