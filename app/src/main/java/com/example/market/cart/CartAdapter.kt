package com.example.market.cart

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation
import com.example.market.R
import com.example.market.databinding.CategoryCardBinding
import com.example.market.databinding.ItemCartProductBinding
import com.example.market.home.CatDiffCallback
import com.example.market.home.CategoryAdapter
import com.example.market.models.Data
import com.example.market.models.DataXXXXXX
import com.example.market.models.ItemX

class CartAdapter (
    private val onItemClick: ((ItemX) -> Unit)? = null
) : ListAdapter<ItemX, CartAdapter.NoteViewHolder>(UserCartDiffCallback()) {

//    private val colors = listOf(
//        R.color.noteColor1,
//        R.color.noteColor2,
//        R.color.noteColor3,
//        R.color.noteColor4,
//        R.color.noteColor5,
//        R.color.noteColor6
//    )

    inner class NoteViewHolder(val binding: ItemCartProductBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(itemX: ItemX) {
            binding.tvProductPrice.text = itemX.price
            binding.tvProductName.text = itemX.name

            binding.imgProduct.load(itemX.image) {
                crossfade(true)                       // smooth transition
                placeholder(R.drawable.car)           // default placeholder
                error(R.drawable.car)                 // fallback if URL fails


            }

//            val randomColor = colors.random()

//            val drawable = ContextCompat.getDrawable(
//                binding.root.context,
//                R.drawable.note_background
//            )?.mutate()

//            drawable?.setTint(ContextCompat.getColor(binding.root.context, randomColor))

//            binding.root.background = drawable

            binding.btnRemove.setOnClickListener { onItemClick?.invoke(itemX) }

//            binding.root.setOnClickListener { onItemClick?.invoke(itemX) }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val binding = ItemCartProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {



        holder.bind(getItem(position))

    }
}