package az.pekstudios.pekshelf.core.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/** An extra field that the items of one type have. */
@Entity(
    tableName = "type_field",
    foreignKeys = [
        ForeignKey(
            entity = ItemTypeEntity::class,
            parentColumns = ["id"],
            childColumns = ["typeId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("typeId")],
)
data class TypeFieldEntity(
    @PrimaryKey val id: String,
    val typeId: String,
    val name: String,
    /** Text, number, date, yes/no or a list. */
    val kind: String,
    val position: Int,
    /** Two items with the same answer here may be the same thing. */
    val isIdentity: Boolean,
    /** Only for a list: one choice per line. */
    val choices: String = "",
)
