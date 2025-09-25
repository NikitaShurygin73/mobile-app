package com.example.myapplication
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CARDao {
    @Query("SELECT * FROM cars")
    fun getAllCARs(): Flow<List<CAR>>

    @Query("SELECT * FROM cars WHERE id = :carId")
    fun getCARById(carId: Int): Flow<CAR>

    @Insert
    suspend fun insertCAR(car: CAR)

    @Query("DELETE FROM cars")
    suspend fun clearAllCARs()
}