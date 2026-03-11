package com.example.jobapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jobapp.model.Job
import com.example.jobapp.model.JobsApi
import kotlinx.coroutines.launch

class JobViewModel : ViewModel() {

    var jobs = mutableStateListOf<Job>()
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadJobs()
    }

    fun loadJobs() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val api = JobsApi.getInstance()
                val response = api.getJobs()

                jobs.clear()
                jobs.addAll(response.jobs)

                if (jobs.isEmpty()) {
                    errorMessage = "No jobs found"
                }
            } catch (e: Exception) {
                errorMessage = "Error loading jobs"
            } finally {
                isLoading = false
            }
        }
    }
}