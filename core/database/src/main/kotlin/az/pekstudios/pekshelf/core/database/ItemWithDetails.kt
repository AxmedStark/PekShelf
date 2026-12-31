package az.pekstudios.pekshelf.core.database

import androidx.room.Embedded
import androidx.room.Relation

data class ItemWithDetails(
    @Embedded val item: ItemEntity,
    @Relation(parentColumn = "id", entityColumn = "itemId") val barcodes: List<ItemBarcodeEntity>,
    @Relation(parentColumn = "id", entityColumn = "itemId") val values: List<ItemValueEntity>,
)
