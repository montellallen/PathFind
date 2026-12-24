package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.ResumeAiScanner
import com.example.ai.ResumeScanOutcome
import com.example.data.CareerCatalog
import com.example.data.UserPreferencesRepository
import com.example.domain.CareerFilterSort
import com.example.domain.CareerSortOption
import com.example.domain.FloridaLaborRules
import com.example.domain.LaborRuleNotice
import com.example.domain.SalaryFilter
import com.example.model.CareerPath
import com.example.model.ResumeScanResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface ResumeScanUiState {
    data object Idle : ResumeScanUiState
    data object Scanning : ResumeScanUiState
    data class Success(val result: ResumeScanResult) : ResumeScanUiState
    data class Error(val message: String) : ResumeScanUiState
}

const val FILTER_ALL = "All"
const val FILTER_RECOMMENDED = "Recommended"

data class PathFindUiState(
    val isLoading: Boolean = true,
    val displayNameInput: String = "",
    val headlineInput: String = "",
    val birthMonthInput: String = "",
    val birthDayInput: String = "",
    val birthYearInput: String = "",
    val zipInput: String = "32202",
    val situation: String = "Looking for a career pivot",
    val dobError: Boolean = false,
    val zipError: Boolean = false,
    val userAge: Int = 18,
    val userZip: String = "32202",
    val savedDisplayName: String = "",
    val savedHeadline: String = "",
    val profilePicturePath: String? = null,
    val resumeFilePath: String? = null,
    val resumeFileName: String? = null,
    val resumeMimeType: String? = null,
    val resumeSizeBytes: Long = 0L,
    val resumeUpdatedAt: Long = 0L,
    val isSavingPhoto: Boolean = false,
    val isSavingResume: Boolean = false,
    val resumeScanState: ResumeScanUiState = ResumeScanUiState.Idle,
    val laborNotice: LaborRuleNotice = FloridaLaborRules.getLaborRule(18),
    val selectedFieldFilter: String = FILTER_ALL,
    val selectedSalaryFilter: SalaryFilter = SalaryFilter.ANY,
    val selectedSortOption: CareerSortOption = CareerSortOption.SKILL_RELEVANCE,
    val pathSearchQuery: String = "",
    val availableFields: List<String> = listOf(FILTER_ALL),
    val unlockedCareersCount: Int = 0,
    val filteredCareers: List<CareerPath> = emptyList(),
    val selectedCareerIds: List<String> = emptyList(),
    val hasCompletedOnboarding: Boolean = false,
) {
    val selectedCareers: List<CareerPath>
        get() = CareerCatalog.careers.filter { it.id in selectedCareerIds }

    val hasResume: Boolean
        get() = !resumeFilePath.isNullOrBlank() && !resumeFileName.isNullOrBlank()

    val resumeScanResult: ResumeScanResult?
        get() = (resumeScanState as? ResumeScanUiState.Success)?.result
}

class PathFindViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = UserPreferencesRepository(application.applicationContext)
    private val resumeScanner = ResumeAiScanner()

    private val _uiState = MutableStateFlow(PathFindUiState())
    val uiState: StateFlow<PathFindUiState> = _uiState.asStateFlow()

    val situationOptions: List<String> = listOf(
        "Still in school (Middle/High)",
        "Just graduated / Starting out",
        "Looking for a career pivot",
        "Unemployed & need a job today",
    )

    init {
        viewModelScope.launch {
            val saved = repository.userProfileFlow.first()
            val m = saved.birthMonth.toIntOrNull()
            val d = saved.birthDay.toIntOrNull()
            val y = saved.birthYear.toIntOrNull()
            val computedAge = if (m != null && d != null && y != null) {
                FloridaLaborRules.calculateAge(y, m, d)
            } else {
                null
            }
            val effectiveAge = computedAge ?: 18
            val onboardingComplete = saved.hasCompletedOnboarding && computedAge != null
            val restoredScan = saved.resumeScanJson?.let { ResumeScanResult.fromJsonString(it) }

            _uiState.update { state ->
                val updated = state.copy(
                    isLoading = false,
                    displayNameInput = saved.displayName,
                    headlineInput = saved.headline,
                    savedDisplayName = saved.displayName,
                    savedHeadline = saved.headline,
                    birthMonthInput = saved.birthMonth,
                    birthDayInput = saved.birthDay,
                    birthYearInput = saved.birthYear,
                    zipInput = saved.zipCode.ifBlank { "32202" },
                    situation = saved.situation,
                    userAge = effectiveAge,
                    userZip = saved.zipCode.ifBlank { "32202" },
                    profilePicturePath = saved.profilePicturePath,
                    resumeFilePath = saved.resumeFilePath,
                    resumeFileName = saved.resumeFileName,
                    resumeMimeType = saved.resumeMimeType,
                    resumeSizeBytes = saved.resumeSizeBytes,
                    resumeUpdatedAt = saved.resumeUpdatedAt,
                    resumeScanState = if (restoredScan != null) {
                        ResumeScanUiState.Success(restoredScan)
                    } else {
                        ResumeScanUiState.Idle
                    },
                    laborNotice = FloridaLaborRules.getLaborRule(effectiveAge),
                    hasCompletedOnboarding = onboardingComplete,
                )
                recomputeCareerLists(updated)
            }
        }
    }

    fun onDisplayNameChange(value: String) {
        _uiState.update { it.copy(displayNameInput = value.take(60)) }
    }

    fun onHeadlineChange(value: String) {
        _uiState.update { it.copy(headlineInput = value.take(90)) }
    }

    fun onBirthMonthChange(value: String) {
        val digits = value.filter { it.isDigit() }.take(2)
        _uiState.update { it.copy(birthMonthInput = digits, dobError = false) }
    }

    fun onBirthDayChange(value: String) {
        val digits = value.filter { it.isDigit() }.take(2)
        _uiState.update { it.copy(birthDayInput = digits, dobError = false) }
    }

    fun onBirthYearChange(value: String) {
        val digits = value.filter { it.isDigit() }.take(4)
        _uiState.update { it.copy(birthYearInput = digits, dobError = false) }
    }

    fun onZipChange(value: String) {
        val digits = value.filter { it.isDigit() }.take(5)
        _uiState.update { it.copy(zipInput = digits, zipError = false) }
    }

    fun onSituationChange(value: String) {
        _uiState.update { it.copy(situation = value) }
    }

    fun onPathSearchQueryChange(value: String) {
        _uiState.update { state ->
            recomputeCareerLists(state.copy(pathSearchQuery = value.take(60)))
        }
    }

    fun saveProfile(onSuccess: () -> Unit) {
        val current = _uiState.value
        val month = current.birthMonthInput.toIntOrNull()
        val day = current.birthDayInput.toIntOrNull()
        val year = current.birthYearInput.toIntOrNull()
        val age = if (month != null && day != null && year != null) {
            FloridaLaborRules.calculateAge(year, month, day)
        } else {
            null
        }

        val cleanZip = current.zipInput.trim().ifEmpty { "32202" }
        val isZipValid = cleanZip.length == 5 && cleanZip.all { it.isDigit() }

        if (age == null || !isZipValid) {
            _uiState.update {
                it.copy(
                    dobError = age == null,
                    zipError = !isZipValid,
                )
            }
            return
        }

        val cleanName = current.displayNameInput.trim()
        val cleanHeadline = current.headlineInput.trim()

        _uiState.update { state ->
            val updated = state.copy(
                dobError = false,
                zipError = false,
                savedDisplayName = cleanName,
                displayNameInput = cleanName,
                savedHeadline = cleanHeadline,
                headlineInput = cleanHeadline,
                userAge = age,
                userZip = cleanZip,
                zipInput = cleanZip,
                laborNotice = FloridaLaborRules.getLaborRule(age),
                selectedFieldFilter = FILTER_ALL,
                hasCompletedOnboarding = true,
            )
            recomputeCareerLists(updated)
        }

        viewModelScope.launch {
            repository.saveProfile(
                displayName = cleanName,
                headline = cleanHeadline,
                birthMonth = current.birthMonthInput,
                birthDay = current.birthDayInput,
                birthYear = current.birthYearInput,
                zipCode = cleanZip,
                situation = current.situation,
            )
        }

        onSuccess()
    }

    fun onProfilePhotoPicked(uri: Uri, onComplete: (Boolean) -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSavingPhoto = true) }
            val savedPath = repository.saveProfilePictureFromUri(uri)
            _uiState.update {
                it.copy(
                    isSavingPhoto = false,
                    profilePicturePath = savedPath ?: it.profilePicturePath,
                )
            }
            onComplete(savedPath != null)
        }
    }

    fun onRemoveProfilePhoto(onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.removeProfilePicture()
            _uiState.update { it.copy(profilePicturePath = null) }
            onComplete()
        }
    }

    fun onResumePicked(uri: Uri, onComplete: (Boolean) -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSavingResume = true) }
            val saved = repository.saveResumeFromUri(uri)
            if (saved != null) {
                _uiState.update { state ->
                    recomputeCareerLists(
                        state.copy(
                            isSavingResume = false,
                            resumeFilePath = saved.filePath,
                            resumeFileName = saved.fileName,
                            resumeMimeType = saved.mimeType,
                            resumeSizeBytes = saved.sizeBytes,
                            resumeUpdatedAt = saved.updatedAt,
                            resumeScanState = ResumeScanUiState.Scanning,
                        )
                    )
                }
                onComplete(true)
                runResumeScan(
                    filePath = saved.filePath,
                    fileName = saved.fileName,
                    mimeType = saved.mimeType,
                )
            } else {
                _uiState.update { it.copy(isSavingResume = false) }
                onComplete(false)
            }
        }
    }

    fun rescanCurrentResume() {
        val state = _uiState.value
        val path = state.resumeFilePath ?: return
        val name = state.resumeFileName ?: return
        val mime = state.resumeMimeType.orEmpty()
        viewModelScope.launch {
            _uiState.update { it.copy(resumeScanState = ResumeScanUiState.Scanning) }
            runResumeScan(filePath = path, fileName = name, mimeType = mime)
        }
    }

    private suspend fun runResumeScan(
        filePath: String,
        fileName: String,
        mimeType: String,
    ) {
        val age = _uiState.value.userAge
        when (
            val outcome = resumeScanner.scanResume(
                filePath = filePath,
                fileName = fileName,
                mimeType = mimeType,
                userAge = age,
            )
        ) {
            is ResumeScanOutcome.Success -> {
                repository.saveResumeScanJson(outcome.result.toJsonString())
                _uiState.update { state ->
                    recomputeCareerLists(
                        state.copy(resumeScanState = ResumeScanUiState.Success(outcome.result))
                    )
                }
            }
            is ResumeScanOutcome.Failure -> {
                _uiState.update { state ->
                    state.copy(resumeScanState = ResumeScanUiState.Error(outcome.message))
                }
            }
        }
    }

    fun onRemoveResume(onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.removeResume()
            _uiState.update { state ->
                recomputeCareerLists(
                    state.copy(
                        resumeFilePath = null,
                        resumeFileName = null,
                        resumeMimeType = null,
                        resumeSizeBytes = 0L,
                        resumeUpdatedAt = 0L,
                        resumeScanState = ResumeScanUiState.Idle,
                        selectedFieldFilter = if (state.selectedFieldFilter == FILTER_RECOMMENDED) {
                            FILTER_ALL
                        } else {
                            state.selectedFieldFilter
                        },
                    )
                )
            }
            onComplete()
        }
    }

    fun onFieldFilterSelected(field: String) {
        _uiState.update { state ->
            recomputeCareerLists(state.copy(selectedFieldFilter = field))
        }
    }

    fun onSalaryFilterSelected(salaryFilter: SalaryFilter) {
        _uiState.update { state ->
            recomputeCareerLists(state.copy(selectedSalaryFilter = salaryFilter))
        }
    }

    fun onSortOptionSelected(sortOption: CareerSortOption) {
        _uiState.update { state ->
            recomputeCareerLists(state.copy(selectedSortOption = sortOption))
        }
    }

    fun clearPathFilters() {
        _uiState.update { state ->
            recomputeCareerLists(
                state.copy(
                    selectedFieldFilter = FILTER_ALL,
                    selectedSalaryFilter = SalaryFilter.ANY,
                    selectedSortOption = CareerSortOption.SKILL_RELEVANCE,
                    pathSearchQuery = "",
                )
            )
        }
    }

    fun onToggleCareerSelection(careerId: String) {
        _uiState.update { state ->
            val currentSelection = state.selectedCareerIds
            val nextSelection = if (careerId in currentSelection) {
                currentSelection - careerId
            } else if (currentSelection.size < 4) {
                currentSelection + careerId
            } else {
                currentSelection
            }
            state.copy(selectedCareerIds = nextSelection)
        }
    }

    fun clearSelection() {
        _uiState.update { it.copy(selectedCareerIds = emptyList()) }
    }

    private fun recomputeCareerLists(state: PathFindUiState): PathFindUiState {
        val ageEligible = CareerCatalog.careers.filter { state.userAge >= it.minAge }
        val scanResult = state.resumeScanResult
        val matchScoreById = scanResult?.recommendedCareers?.associate { it.careerId to it.matchPercent }.orEmpty()
        val hasMatches = matchScoreById.isNotEmpty()

        val fieldOptions = buildList {
            add(FILTER_ALL)
            if (hasMatches) add(FILTER_RECOMMENDED)
            addAll(ageEligible.map { it.field }.distinct())
        }
        val activeFilter = if (state.selectedFieldFilter in fieldOptions) {
            state.selectedFieldFilter
        } else {
            FILTER_ALL
        }

        val byField = when (activeFilter) {
            FILTER_ALL -> ageEligible
            FILTER_RECOMMENDED -> ageEligible.filter { it.id in matchScoreById }
            else -> ageEligible.filter { it.field == activeFilter }
        }

        val bySalary = byField.filter { CareerFilterSort.matchesSalaryFilter(it, state.selectedSalaryFilter) }

        val query = state.pathSearchQuery.trim().lowercase()
        val bySearch = if (query.isEmpty()) {
            bySalary
        } else {
            bySalary.filter { c ->
                c.title.lowercase().contains(query) ||
                    c.field.lowercase().contains(query) ||
                    c.nextStep.lowercase().contains(query) ||
                    c.barrier.lowercase().contains(query)
            }
        }

        val ordered = CareerFilterSort.sortCareers(
            careers = bySearch,
            sortOption = state.selectedSortOption,
            scanResult = scanResult,
        )

        val validSelection = state.selectedCareerIds.filter { id -> ageEligible.any { it.id == id } }

        return state.copy(
            availableFields = fieldOptions,
            unlockedCareersCount = ageEligible.size,
            selectedFieldFilter = activeFilter,
            filteredCareers = ordered,
            selectedCareerIds = validSelection,
        )
    }
}
