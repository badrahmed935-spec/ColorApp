package com.example.colorapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.navigation.findNavController
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ColorListAdapter : ListAdapter <Color, ColorListAdapter.ColorViewHolder>(ColorDiffUtil()) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ColorViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_color,parent,false)
        return ColorViewHolder(view)
    }

    override fun onBindViewHolder(holder: ColorViewHolder, position: Int) {
        val color = getItem(position)
        holder.hexText.text=color.hex
        holder.container.setBackgroundColor(
            Color.parseColor(color.hex)
        )
        holder.itemView.setOnClickListener {
            val bundle = Bundle()
            bundle.putString("hex", color.hex)

            holder.itemView.findNavController()
                .navigate(R.id.detailsFragment, bundle)
        }
    }

    class ColorViewHolder (itemView : View) : RecyclerView.ViewHolder(itemView){
        val hexText = itemView.findViewById<TextView>(R.id.hexText)
        val container =itemView.findViewById<LinearLayout>(R.id.colorContainer)
     }


}