package az.pekstudios.pekshelf.core.database

import androidx.room.Entity
import androidx.room.PrimaryKey

/** What kind of things a collection holds, for example Hot Wheels. All ids are random, so an import never mixes them. */
@Entity(tableName = "item_type")
data class ItemTypeEntity(@PrimaryKey val id: String, val name: String, val icon: String)
