package com.example.mvvm_test.utils.commonAdapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvm_test.R
import com.example.mvvm_test.databinding.ItemMailBinding
import com.example.mvvm_test.domain.model.response.Venue
import com.example.mvvm_test.viewModel.allMatchesViewmodel.AllMatchesViewModel

class AllMatchesAdapter(
    private val viewModel: AllMatchesViewModel
) : ListAdapter<Venue, AllMatchesAdapter.MatchViewHolder>(DiffCallback()) {

    private var savedIds: List<String> = emptyList()

    inner class MatchViewHolder(val binding: ItemMailBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MatchViewHolder {
        val binding = ItemMailBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MatchViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MatchViewHolder, position: Int) {
        val item = getItem(position)

        holder.binding.tvName.text = item.name
        holder.binding.tvLocation.text = item.location.address

        val isSaved = savedIds.contains(item.id)

        holder.binding.icSaved.setImageResource(
            if (isSaved) R.drawable.ic_saved
            else R.drawable.ic_unsaved
        )

        holder.binding.icSaved.setOnClickListener {
            viewModel.toggleSave(item.id, item.name)
        }
    }

    fun updateSavedIds(ids: List<String>) {
        savedIds = ids
        notifyDataSetChanged()
    }

    class DiffCallback : DiffUtil.ItemCallback<Venue>() {
        override fun areItemsTheSame(oldItem: Venue, newItem: Venue) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Venue, newItem: Venue) =
            oldItem == newItem
    }
}
