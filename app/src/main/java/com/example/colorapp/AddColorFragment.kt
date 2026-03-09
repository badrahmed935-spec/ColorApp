package com.example.colorapp

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import androidx.fragment.app.Fragment

class AddColorFragment : Fragment(R.layout.fragment_add_color) {

    var red = 0
    var green = 0
    var blue = 0

    lateinit var redSeek: SeekBar
    lateinit var greenSeek: SeekBar
    lateinit var blueSeek: SeekBar

    lateinit var colorPreview: View
    lateinit var hexText: TextView
    lateinit var saveBtn: Button

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        redSeek = view.findViewById(R.id.redSeekBar)
        greenSeek = view.findViewById(R.id.greenSeekBar)
        blueSeek = view.findViewById(R.id.blueSeekBar)

        colorPreview = view.findViewById(R.id.colorPreview)
        hexText = view.findViewById(R.id.hexText)
        saveBtn = view.findViewById(R.id.saveColorButton)

        redSeek.setOnSeekBarChangeListener(seekListener)
        greenSeek.setOnSeekBarChangeListener(seekListener)
        blueSeek.setOnSeekBarChangeListener(seekListener)

        saveBtn.setOnClickListener {

            val hex = hexText.text.toString()

            val dao = colorDatabase.getInstance(requireContext()).colorDao()

            val color = Color(
                0,
                hex,
                "custom"
            )

            dao.insert(color)

            requireActivity().onBackPressed()
        }
    }

    val seekListener = object : SeekBar.OnSeekBarChangeListener {

        override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {

            red = redSeek.progress
            green = greenSeek.progress
            blue = blueSeek.progress

            val color = Color.rgb(red, green, blue)

            colorPreview.setBackgroundColor(color)

            val hex = String.format("#%02X%02X%02X", red, green, blue)

            hexText.text = hex
        }

        override fun onStartTrackingTouch(seekBar: SeekBar?) {}
        override fun onStopTrackingTouch(seekBar: SeekBar?) {}
    }
}