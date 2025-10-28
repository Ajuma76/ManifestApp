package com.example.manifest.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [Item::class], version = 1, exportSchema = false)
abstract class ManifestDatabase : RoomDatabase() {

    abstract fun itemDao() : ItemDao

    companion object {
        @Volatile
        private var Instance: ManifestDatabase? = null

        fun getDatabase(context: Context): ManifestDatabase {
          return Instance ?: synchronized(this) {
              Room.databaseBuilder(context, ManifestDatabase::class.java, "item_database")
                  .build()
                  .also { Instance = it }
          }
        }
    }
}