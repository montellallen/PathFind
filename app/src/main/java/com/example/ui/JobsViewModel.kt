package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.network.LiveJobListing
import com.example.data.network.TheirStackErrorKind
import com.example.data.network.TheirStackRepository
import com.example.data.network.TheirStackResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface JobsFeedState {
    data object Unconfigured : JobsFeedState
    data object Idle : JobsFeedState
    data object Loading : JobsFeedState
    data class Success(val jobs: List<LiveJobListing>) : JobsFeedState
    data object Empty : JobsFeedState
    data class Error(val kind: TheirStackErrorKind) : JobsFeedState
}

data class JobsScreenUiState(
    val queryInput: String = "",
    val locationInput: String = "Jacksonville",
    val remoteOnly: Boolean = false,
    val creditsRemaining: Int? = null,
    val feedState: JobsFeedState = JobsFeedState.Idle,
)

class JobsViewModel(
    private val repository: TheirStackRepository = TheirStackRepository(),
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        JobsScreenUiState(
            feedState = if (repository.isConfigured()) {
                JobsFeedState.Idle
            } else {
                JobsFeedState.Unconfigured
            },
        )
    )
    val uiState: StateFlow<JobsScreenUiState> = _uiState.asStateFlow()

    val quickQueries: List<String> = listOf(
        "IT Help Desk",
        "Cybersecurity",
        "Security Officer",
        "Patient Transport",
        "Retail Associate",
    )

    fun onQueryChange(value: String) {
        _uiState.update { it.copy(queryInput = value.take(80)) }
    }

    fun onLocationChange(value: String) {
        _uiState.update { it.copy(locationInput = value.take(60)) }
    }

    fun onToggleRemoteOnly() {
        _uiState.update { it.copy(remoteOnly = !it.remoteOnly) }
    }

    fun searchForCareer(title: String) {
        val cleaned = title
            .replace(Regex("\\s*\\([^)]*\\)\\s*"), " ")
            .replace(Regex("^Tier\\s*1\\s*", RegexOption.IGNORE_CASE), "")
            .trim()
        _uiState.update { it.copy(queryInput = cleaned) }
        executeSearch()
    }

    fun executeSearch() {
        if (!repository.isConfigured()) {
            _uiState.update { it.copy(feedState = JobsFeedState.Unconfigured) }
            return
        }

        val current = _uiState.value
        _uiState.update { it.copy(feedState = JobsFeedState.Loading) }

        viewModelScope.launch {
            val result = repository.searchJobs(
                query = current.queryInput,
                location = current.locationInput,
                remoteOnly = current.remoteOnly,
                limit = 10,
            )
            _uiState.update { state ->
                when (result) {
                    is TheirStackResult.MissingApiKey -> {
                        state.copy(feedState = JobsFeedState.Unconfigured)
                    }
                    is TheirStackResult.Error -> {
                        state.copy(feedState = JobsFeedState.Error(result.kind))
                    }
                    is TheirStackResult.Success -> {
                        state.copy(
                            creditsRemaining = result.creditsRemaining ?: state.creditsRemaining,
                            feedState = if (result.jobs.isEmpty()) {
                                JobsFeedState.Empty
                            } else {
                                JobsFeedState.Success(result.jobs)
                            },
                        )
                    }
                }
            }
        }
    }
}
