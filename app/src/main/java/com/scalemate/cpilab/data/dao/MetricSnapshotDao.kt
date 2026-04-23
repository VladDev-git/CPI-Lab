package com.scalemate.cpilab.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.scalemate.cpilab.data.entity.MetricSnapshotEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MetricSnapshotDao {

    @Query("""
        SELECT * FROM metric_snapshots
        WHERE campaignId = :campaignId
        ORDER BY recordedAt ASC
    """)
    fun observeByCampaignId(campaignId: Long): Flow<List<MetricSnapshotEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: MetricSnapshotEntity): Long

    @Query("DELETE FROM metric_snapshots WHERE campaignId = :campaignId")
    suspend fun deleteByCampaignId(campaignId: Long)

    @Query("SELECT * FROM metric_snapshots")
    fun observeAll(): Flow<List<MetricSnapshotEntity>>
}