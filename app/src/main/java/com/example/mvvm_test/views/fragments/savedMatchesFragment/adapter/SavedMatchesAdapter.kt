package com.example.mvvm_test.views.fragments.savedMatchesFragment.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.mvvm_test.R
import com.example.mvvm_test.databinding.ItemMailBinding
import com.example.mvvm_test.domain.model.roomDb.SavedDataEntity

class SavedMatchesAdapter(
    private val onUnsaveClick: (SavedDataEntity) -> Unit
) :
    ListAdapter<SavedDataEntity, SavedMatchesAdapter.ViewHolder>(Diff()) {

    inner class ViewHolder(val binding: ItemMailBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMailBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)

        holder.binding.tvName.text = item.name
        holder.binding.tvLocation.text = ""
        holder.binding.icSaved.setImageResource(R.drawable.ic_saved)

        holder.binding.icSaved.setOnClickListener {
            onUnsaveClick(item)
        }
    }

    class Diff : DiffUtil.ItemCallback<SavedDataEntity>() {
        override fun areItemsTheSame(
            oldItem: SavedDataEntity,
            newItem: SavedDataEntity
        ) = oldItem.id == newItem.id

        override fun areContentsTheSame(
            oldItem: SavedDataEntity,
            newItem: SavedDataEntity
        ) = oldItem == newItem
    }
}
