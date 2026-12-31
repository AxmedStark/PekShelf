package az.pekstudios.pekshelf.core.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface TypeDao {

    /** The order of the fields is in their position. */
    @Transaction
    @Query("SELECT * FROM item_type ORDER BY name COLLATE NOCASE")
    fun all(): Flow<List<TypeWithFields>>

    /** [fields] are all fields of the type. A field that is missing here is deleted, also in the items. */
    @Transaction
    suspend fun save(type: ItemTypeEntity, fields: List<TypeFieldEntity>) {
        saveType(type)
        deleteOtherFields(type.id, keep = fields.map { it.id })
        saveFields(fields)
    }

    @Query("DELETE FROM item_type WHERE id = :id")
    suspend fun delete(id: String)

    @Upsert
    suspend fun saveType(type: ItemTypeEntity)

    @Upsert
    suspend fun saveFields(fields: List<TypeFieldEntity>)

    @Query("DELETE FROM type_field WHERE typeId = :typeId AND id NOT IN (:keep)")
    suspend fun deleteOtherFields(typeId: String, keep: List<String>)
}
