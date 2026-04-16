package com.example.mvvm_test.views.fragments.allMatchesFragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.mvvm_test.databinding.FragmentAllMatchesBinding
import com.example.mvvm_test.services.ApiInstance
import com.example.mvvm_test.services.ApiServices
import com.example.mvvm_test.services.Repo
import com.example.mvvm_test.services.roomServices.appDatabase.AppDatabase
import com.example.mvvm_test.utils.commonAdapters.AllMatchesAdapter
import com.example.mvvm_test.viewModel.allMatchesViewmodel.AllMatchesViewModel
import com.example.mvvm_test.viewModel.allMatchesViewmodel.AllMatchesViewModelFactory

class AllMatchesFragment : Fragment() {

    private lateinit var binding: FragmentAllMatchesBinding
    private lateinit var adapter: AllMatchesAdapter
    private lateinit var viewModel: AllMatchesViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentAllMatchesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val apiService = ApiInstance.createService(ApiServices::class.java)
        val db = AppDatabase.getDatabase(requireContext())
        val repo = Repo(apiService, db.savedDataDao())

        val factory = AllMatchesViewModelFactory(repo)
        viewModel = ViewModelProvider(this, factory)[AllMatchesViewModel::class.java]

        adapter = AllMatchesAdapter(viewModel)
        binding.rvAllMatches.adapter = adapter

        viewModel.matches.observe(viewLifecycleOwner) {
            adapter.submitList(it)
        }

        lifecycleScope.launchWhenStarted {
            viewModel.savedIds.collect {
                adapter.updateSavedIds(it)
            }
        }

        viewModel.fetchMatches()
    }


}