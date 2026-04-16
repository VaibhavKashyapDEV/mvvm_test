package com.example.mvvm_test.domain.model.roomDb

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_data")

data class SavedDataEntity(
    @PrimaryKey
    val id: String,
    val name: String,
//    val address: String
)
