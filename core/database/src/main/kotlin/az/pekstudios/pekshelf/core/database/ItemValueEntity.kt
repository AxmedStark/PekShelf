package az.pekstudios.pekshelf.core.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

/** What an item says in one extra field of its type. */
@Entity(
    tableName = "item_value",
    primaryKeys = ["itemId", "fieldId"],
    foreignKeys = [
        ForeignKey(
            entity = ItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.CASCADE,
        ),
        ForeignKey(
            entity = TypeFieldEntity::class,
            parentColumns = ["id"],
            childColumns = ["fieldId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("fieldId")],
)
data class ItemValueEntity(val itemId: String, val fieldId: String, val value: String)
