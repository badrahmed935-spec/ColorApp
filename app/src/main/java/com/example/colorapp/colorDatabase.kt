package com.example.colorapp

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database ( entities = [Color :: class] , version = 1)
 abstract class colorDatabase : RoomDatabase () {
    abstract fun colorDao (): colorDao
    companion object {
        @Volatile
        private var INSTANCE :colorDatabase ?=null
        fun getInstance (context : Context ) :colorDatabase {
            return INSTANCE ?: synchronized(this){
                INSTANCE ?:Room.databaseBuilder(
                    context.applicationContext,
                    colorDatabase::class.java, "color_database"
                ).allowMainThreadQueries()
                    .build()
                    .also { INSTANCE =it }
            }
        }
    }

}