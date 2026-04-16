package com.example.mvvm_test.services

import com.example.mvvm_test.domain.model.response.AllMailResp
import com.example.mvvm_test.domain.model.roomDb.SavedDataEntity
import com.example.mvvm_test.services.roomServices.SavedDataDao
import kotlinx.coroutines.flow.Flow

class Repo(
    private val apiServices: ApiServices,
    private val dao: SavedDataDao
) {

    suspend fun getAllData(): Result<AllMailResp> {
        return try {
            Result.success(apiServices.getAllData())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun saveMatch(id: String, name: String) {
        dao.insert(SavedDataEntity(id, name))
    }

    suspend fun deleteMatch(id: String) {
        dao.deleteById(id)
    }

    fun getSavedMatches(): Flow<List<SavedDataEntity>> =
        dao.getAllSaved()

    fun getSavedIds(): Flow<List<String>> =
        dao.getAllSavedIds()
}
