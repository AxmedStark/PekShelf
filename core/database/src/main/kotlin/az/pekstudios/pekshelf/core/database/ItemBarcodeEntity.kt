package az.pekstudios.pekshelf.core.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

/** One item can have several barcodes, and several items can share one. */
@Entity(
    tableName = "item_barcode",
    primaryKeys = ["itemId", "code"],
    foreignKeys = [
        ForeignKey(
            entity = ItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("code")],
)
data class ItemBarcodeEntity(val itemId: String, val code: String)
