package az.pekstudios.pekshelf.core.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/** A type cannot be deleted while it has a collection. */
@Entity(
    tableName = "collection",
    foreignKeys = [
        ForeignKey(
            entity = ItemTypeEntity::class,
            parentColumns = ["id"],
            childColumns = ["typeId"],
            onDelete = ForeignKey.RESTRICT,
        ),
    ],
    indices = [Index("typeId")],
)
data class CollectionEntity(@PrimaryKey val id: String, val typeId: String, val name: String)
