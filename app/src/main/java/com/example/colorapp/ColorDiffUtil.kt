package com.example.colorapp

import androidx.recyclerview.widget.DiffUtil

class ColorDiffUtil : DiffUtil.ItemCallback<Color>() {
    override fun areItemsTheSame(oldItem: Color, newItem: Color): Boolean {
        return oldItem._id==newItem._id
    }

    override fun areContentsTheSame(oldItem: Color, newItem: Color): Boolean {
        return oldItem==newItem
    }

}