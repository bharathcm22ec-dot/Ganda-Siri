package com.gandhasiri.app.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity for annual growth measurements of a tree.
 * Displayed in the Growth History bar chart on Tree Detail screen.
 */
@Entity(
    tableName = "growth_records",
    foreignKeys = [
        ForeignKey(
            entity = SandalwoodTree::class,
            parentColumns = ["id"],
            childColumns = ["treeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("treeId")]
)
data class GrowthRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val treeId: Long,
    val year: Int,
    val circumferenceCm: Float,
    val recordedAt: Long = System.currentTimeMillis()
)
