package com.example.mvvm_test.viewModel.allMatchesViewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvm_test.domain.model.response.Venue
import com.example.mvvm_test.services.Repo
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AllMatchesViewModel(
    private val repo: Repo
) : ViewModel() {

    private val _matches = MutableLiveData<List<Venue>>()
    val matches: LiveData<List<Venue>> = _matches

    val savedIds = repo.getSavedIds()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun fetchMatches() {
        viewModelScope.launch {
            repo.getAllData().onSuccess {
                _matches.value = it.response.venues
            }
        }
    }

    fun toggleSave(id: String, name: String) {
        viewModelScope.launch {
            if (savedIds.value.contains(id)) {
                repo.deleteMatch(id)
            } else {
                repo.saveMatch(id, name)
            }
        }
    }

    fun deleteMatch(id: String) {
        viewModelScope.launch {
            repo.deleteMatch(id)
        }
    }

    fun getSavedMatches() = repo.getSavedMatches()
}
