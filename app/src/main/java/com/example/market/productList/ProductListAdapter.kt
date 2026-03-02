package com.example.market.productList

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import com.example.market.R
import com.example.market.databinding.CategoryCardBinding
import com.example.market.databinding.ItemProductBinding
import com.example.market.home.CatDiffCallback
import com.example.market.home.CategoryAdapter
import com.example.market.models.Data
import com.example.market.models.DataX

class ProductListAdapter (
    private val onItemClick: ((DataX) -> Unit)? = null
) : ListAdapter<DataX, ProductListAdapter.NoteViewHolder>(ListDiffCallback()) {

//    private val colors = listOf(
//        R.color.noteColor1,
//        R.color.noteColor2,
//        R.color.noteColor3,
//        R.color.noteColor4,
//        R.color.noteColor5,
//        R.color.noteColor6
//    )

    inner class NoteViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(data: DataX) {
            binding.productName.text = data.title
            binding.productPrice.text = data.price.toString()
            binding.productImage.load(data.image) {
                crossfade(true)                       // smooth transition
                placeholder(R.drawable.img_2)           // default placeholder
                error(R.drawable.img_2)                 // fallback if URL fails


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
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {



        holder.bind(getItem(position))

    }

}