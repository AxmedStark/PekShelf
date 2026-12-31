package az.pekstudios.pekshelf.core.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/** One thing the user owns. Only the name must be filled in. */
@Entity(
    tableName = "item",
    foreignKeys = [
        ForeignKey(
            entity = CollectionEntity::class,
            parentColumns = ["id"],
            childColumns = ["collectionId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("collectionId"), Index("number")],
)
data class ItemEntity(
    @PrimaryKey val id: String,
    val collectionId: String,
    val name: String,
    /** In milliseconds since 1970. */
    val createdAt: Long,
    /** The number of the maker. Text, because it can have letters and zeros in front. */
    val number: String? = null,
    val condition: String? = null,
    /** In the smallest unit of [currency], so that sums are exact. */
    val price: Long? = null,
    val currency: String? = null,
    /** Like 2026-12-31. */
    val boughtOn: String? = null,
    val notes: String = "",
    val count: Int = 1,
)
