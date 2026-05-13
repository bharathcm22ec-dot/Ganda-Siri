package com.gandhasiri.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gandhasiri.app.data.local.dao.GrowthDao
import com.gandhasiri.app.data.local.dao.TreeDao
import com.gandhasiri.app.data.model.GrowthRecord
import com.gandhasiri.app.data.model.SandalwoodTree

@Database(
    entities = [
        SandalwoodTree::class,
        GrowthRecord::class
    ],
    version = 1,
    exportSchema = false
)
abstract class GandhaSiriDatabase : RoomDatabase() {
    abstract fun treeDao(): TreeDao
    abstract fun growthDao(): GrowthDao
}
