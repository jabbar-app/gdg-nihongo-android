package id.jabbar.nihongo.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import id.jabbar.nihongo.data.api.ApiService
import id.jabbar.nihongo.data.repository.NihongoRepository
import id.jabbar.nihongo.domain.AnalyzeUseCase
import id.jabbar.nihongo.viewmodel.MainViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideApiService(): ApiService {
        return Retrofit.Builder()
            .baseUrl("https://your-cloud-run-url.a.run.app/") // TODO: Replace with your Cloud Run URL
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideNihongoRepository(apiService: ApiService): NihongoRepository {
        return NihongoRepository(apiService)
    }

    @Provides
    @Singleton
    fun provideAnalyzeUseCase(repository: NihongoRepository): AnalyzeUseCase {
        return AnalyzeUseCase(repository)
    }

    @Provides
    fun provideMainViewModel(analyzeUseCase: AnalyzeUseCase): MainViewModel {
        return MainViewModel(analyzeUseCase)
    }
}
