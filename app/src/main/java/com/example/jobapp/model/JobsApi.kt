package com.example.jobapp.model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

const val BASE_URL = "https://remotive.com/api/"

data class JobsResponse(
    val jobs: List<Job>
)

interface JobsApi {

    @GET("remote-jobs")
    suspend fun getJobs(
        @Query("limit") limit: Int = 20
    ): JobsResponse

    companion object {
        private var jobsService: JobsApi? = null

        fun getInstance(): JobsApi {
            if (jobsService == null) {
                jobsService = Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
                    .create(JobsApi::class.java)
            }
            return jobsService!!
        }
    }
}