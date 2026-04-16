package com.example.mvvm_test.viewModel.allMatchesViewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.mvvm_test.services.Repo

class AllMatchesViewModelFactory(
    private val repo: Repo
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AllMatchesViewModel(repo) as T
    }
}
