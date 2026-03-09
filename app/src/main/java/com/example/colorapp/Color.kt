package com.example.colorapp

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName="Colors")
data class Color (
    @PrimaryKey(autoGenerate = true) val _id: Int =0,
    @ColumnInfo (name ="hex_color") val hex : String,
    val name : String
) {
    companion object {
        fun parseColor(hex: String): Int {
            return android.graphics.Color.parseColor(hex)
        }
    }

}