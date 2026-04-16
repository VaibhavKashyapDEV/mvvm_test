package com.example.mvvm_test.views.fragments.savedMatchesFragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.mvvm_test.databinding.FragmentSavedMatchesBinding
import com.example.mvvm_test.services.ApiInstance
import com.example.mvvm_test.services.ApiServices
import com.example.mvvm_test.services.Repo
import com.example.mvvm_test.services.roomServices.appDatabase.AppDatabase
import com.example.mvvm_test.viewModel.allMatchesViewmodel.AllMatchesViewModel
import com.example.mvvm_test.viewModel.allMatchesViewmodel.AllMatchesViewModelFactory
import com.example.mvvm_test.views.fragments.savedMatchesFragment.adapter.SavedMatchesAdapter

class SavedMatchesFragment : Fragment() {

    private lateinit var binding: FragmentSavedMatchesBinding
    private lateinit var adapter: SavedMatchesAdapter
    private lateinit var viewModel: AllMatchesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentSavedMatchesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val apiService = ApiInstance.createService(ApiServices::class.java)
        val db = AppDatabase.getDatabase(requireContext())
        val repo = Repo(apiService, db.savedDataDao())
        val factory = AllMatchesViewModelFactory(repo)

        viewModel = ViewModelProvider(this, factory)[AllMatchesViewModel::class.java]

        adapter = SavedMatchesAdapter { savedItem ->
            viewModel.deleteMatch(savedItem.id)
        }

        binding.rvAllMatches.adapter = adapter

        lifecycleScope.launchWhenStarted {
            viewModel.getSavedMatches().collect { list ->
                adapter.submitList(list)
            }
        }
    }

}