package com.android.main.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.android.main.data.dto.CharacterDto
import com.android.main.databinding.CharacterItemFragmentBinding

class CharactersAdapter: PagingDataAdapter<CharacterDto, CharactersAdapter.Holder>(DiffUtilCallback()) {


    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = getItem(position)

        item?.let {
            holder.viewBinding.name.text = it.name
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val binding = CharacterItemFragmentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return Holder(binding)
    }

    class Holder(val viewBinding: CharacterItemFragmentBinding): ViewHolder(viewBinding.root)

    class DiffUtilCallback: DiffUtil.ItemCallback<CharacterDto>() {
        override fun areItemsTheSame(oldItem: CharacterDto, newItem: CharacterDto): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: CharacterDto, newItem: CharacterDto): Boolean {
            return oldItem == newItem
        }
    }
}