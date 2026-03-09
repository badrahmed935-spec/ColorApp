package com.example.colorapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetailsFragment : Fragment(R.layout.fragment_details) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val colorPreview = view.findViewById<View>(R.id.colorPreview)
        val hexText = view.findViewById<TextView>(R.id.hexText)

        val hex = arguments?.getString("hex")

        if (hex != null) {

            colorPreview.setBackgroundColor(Color.parseColor(hex))
            hexText.text = hex

        }
    }
}