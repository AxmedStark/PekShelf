package az.pekstudios.pekshelf.core.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface CollectionDao {

    @Query("SELECT * FROM collection ORDER BY name COLLATE NOCASE")
    fun all(): Flow<List<CollectionEntity>>

    @Upsert
    suspend fun save(collection: CollectionEntity)

    /** Deletes its items too. */
    @Query("DELETE FROM collection WHERE id = :id")
    suspend fun delete(id: String)
}
