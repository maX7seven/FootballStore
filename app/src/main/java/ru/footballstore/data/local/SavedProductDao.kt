package ru.footballstore.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedProductDao {
    @Query("SELECT * FROM saved_products ORDER BY title")
    fun observeAll(): Flow<List<SavedProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: SavedProductEntity)

    @Query("DELETE FROM saved_products WHERE id = :productId")
    suspend fun delete(productId: Int)
}
