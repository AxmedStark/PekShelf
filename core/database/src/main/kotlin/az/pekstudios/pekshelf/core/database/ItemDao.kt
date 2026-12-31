package az.pekstudios.pekshelf.core.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {

    /** The newest first. */
    @Transaction
    @Query("SELECT * FROM item WHERE collectionId = :collectionId ORDER BY createdAt DESC, id")
    fun inCollection(collectionId: String): Flow<List<ItemWithDetails>>

    @Transaction
    @Query("SELECT * FROM item WHERE id = :id")
    suspend fun find(id: String): ItemWithDetails?

    /** In all collections. */
    @Transaction
    @Query("SELECT * FROM item WHERE id IN (SELECT itemId FROM item_barcode WHERE code = :code)")
    suspend fun withBarcode(code: String): List<ItemWithDetails>

    /** [barcodes] and [values] are all that the item has. What is missing here is deleted. */
    @Transaction
    suspend fun save(item: ItemEntity, barcodes: List<String>, values: List<ItemValueEntity>) {
        saveItem(item)
        deleteBarcodes(item.id)
        saveBarcodes(barcodes.map { ItemBarcodeEntity(item.id, it) })
        deleteValues(item.id)
        saveValues(values)
    }

    @Query("DELETE FROM item WHERE id = :id")
    suspend fun delete(id: String)

    @Upsert
    suspend fun saveItem(item: ItemEntity)

    @Upsert
    suspend fun saveBarcodes(barcodes: List<ItemBarcodeEntity>)

    @Upsert
    suspend fun saveValues(values: List<ItemValueEntity>)

    @Query("DELETE FROM item_barcode WHERE itemId = :itemId")
    suspend fun deleteBarcodes(itemId: String)

    @Query("DELETE FROM item_value WHERE itemId = :itemId")
    suspend fun deleteValues(itemId: String)
}
