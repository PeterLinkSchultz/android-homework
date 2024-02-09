package com.android.main.presentation.Character

import android.content.res.Resources
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.android.main.R
import com.android.main.data.dto.CharacterDto
import com.android.main.databinding.CharacterItemFragmentBinding
import com.android.main.entity.Status
import com.bumptech.glide.Glide

class CharactersAdapter(
    private val resources: Resources,
    val onClickItem: (item: CharacterDto) -> Unit
): PagingDataAdapter<CharacterDto, CharactersAdapter.Holder>(
    DiffUtilCallback()
) {

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val item = getItem(position)

        item?.let {
            holder.viewBinding.root.setOnClickListener {
                onClickItem(item)
            }
            holder.viewBinding.name.text = it.name
            Glide.with(holder.viewBinding.root)
                .load(item.image)
                .placeholder(R.drawable.img_glide_placeholder)
                .into(holder.viewBinding.avatar)
            val statusColorResource = when(item.status) {
                Status.Alive -> R.drawable.status_alive
                Status.Dead -> R.drawable.status_dead
                Status.unknown -> R.drawable.status_unknown
            }
            holder.viewBinding.status.text = resources.getString(R.string.status, item.status, item.species);
            holder.viewBinding.statusColor.setImageResource(statusColorResource)
            holder.viewBinding.location.text = item.location.name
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