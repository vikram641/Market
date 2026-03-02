package com.example.market.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.size.Scale
import coil.transform.CircleCropTransformation
import com.example.market.R
import com.example.market.databinding.CarouselItemBinding
import com.example.market.databinding.CategoryCardBinding
import com.example.market.databinding.CuratedItemBinding
import com.example.market.models.Data
import com.example.market.models.DataXXX

class BannerAdapter(
    private val onItemClick: ((DataXXX) -> Unit)? = null
) : ListAdapter<DataXXX, BannerAdapter.NoteViewHolder>(BannerDiffCallback()) {

//    private val colors = listOf(
//        R.color.noteColor1,
//        R.color.noteColor2,
//        R.color.noteColor3,
//        R.color.noteColor4,
//        R.color.noteColor5,
//        R.color.noteColor6
//    )

    inner class NoteViewHolder(val binding: CarouselItemBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(data: DataXXX) {

            binding.imageBanner.load(data.banner_url) {
                // smooth transition
                placeholder(R.drawable.car)           // default placeholder
                error(R.drawable.car)                 // fallback if URL fails
//                transformations(CircleCropTransformation())
                crossfade(true)
                scale(Scale.FILL)

            }
//            val randomColor = colors.random()

//            val drawable = ContextCompat.getDrawable(
//                binding.root.context,
//                R.drawable.note_background
//            )?.mutate()

//            drawable?.setTint(ContextCompat.getColor(binding.root.context, randomColor))

//            binding.root.background = drawable

            binding.root.setOnClickListener { onItemClick?.invoke(data) }

            binding.root.setOnClickListener { onItemClick?.invoke(data) }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = CarouselItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {



        holder.bind(getItem(position))

    }
}