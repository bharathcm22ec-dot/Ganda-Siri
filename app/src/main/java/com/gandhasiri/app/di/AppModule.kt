package com.gandhasiri.app.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.gandhasiri.app.data.MockData
import com.gandhasiri.app.data.local.GandhaSiriDatabase
import com.gandhasiri.app.data.local.dao.GrowthDao
import com.gandhasiri.app.data.local.dao.TreeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Provider
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context,
        provider: Provider<TreeDao>,
        growthProvider: Provider<GrowthDao>
    ): GandhaSiriDatabase {
        return Room.databaseBuilder(
            context,
            GandhaSiriDatabase::class.java,
            "gandha_siri_db"
        )
        .addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Seed data on first launch
                CoroutineScope(Dispatchers.IO).launch {
                    val treeDao = provider.get()
                    val growthDao = growthProvider.get()
                    MockData.trees.forEach { tree ->
                        treeDao.insertTree(tree)
                    }
                    // Add some dummy growth records for analytics
                    MockData.trees.forEach { tree ->
                        growthDao.insertRecord(com.gandhasiri.app.data.model.GrowthRecord(treeId = tree.id, year = 2022, circumferenceCm = tree.girthCm - 5f))
                        growthDao.insertRecord(com.gandhasiri.app.data.model.GrowthRecord(treeId = tree.id, year = 2023, circumferenceCm = tree.girthCm - 2f))
                        growthDao.insertRecord(com.gandhasiri.app.data.model.GrowthRecord(treeId = tree.id, year = 2024, circumferenceCm = tree.girthCm))
                    }
                }
            }
        })
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    fun provideTreeDao(db: GandhaSiriDatabase): TreeDao = db.treeDao()

    @Provides
    fun provideGrowthDao(db: GandhaSiriDatabase): GrowthDao = db.growthDao()
}
