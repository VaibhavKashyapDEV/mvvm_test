package com.example.mvvm_test.services.roomServices

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.mvvm_test.domain.model.roomDb.SavedDataEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedDataDao {

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insert(match: SavedDataEntity)

        @Query("DELETE FROM saved_data WHERE id = :id")
        suspend fun deleteById(id: String)

        @Query("SELECT * FROM saved_data")
        fun getAllSaved(): Flow<List<SavedDataEntity>>

        @Query("SELECT id FROM saved_data")
        fun getAllSavedIds(): Flow<List<String>>


}
