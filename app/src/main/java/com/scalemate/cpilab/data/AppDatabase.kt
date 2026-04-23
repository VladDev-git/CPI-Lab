package com.scalemate.cpilab.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.scalemate.cpilab.data.dao.CampaignDao
import com.scalemate.cpilab.data.dao.MetricSnapshotDao
import com.scalemate.cpilab.data.entity.CampaignEntity
import com.scalemate.cpilab.data.entity.MetricSnapshotEntity

@Database(
    entities = [
        CampaignEntity::class,
        MetricSnapshotEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun campaignDao(): CampaignDao
    abstract fun metricSnapshotDao(): MetricSnapshotDao
}