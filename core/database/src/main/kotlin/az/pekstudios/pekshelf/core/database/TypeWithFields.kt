package az.pekstudios.pekshelf.core.database

import androidx.room.Embedded
import androidx.room.Relation

data class TypeWithFields(
    @Embedded val type: ItemTypeEntity,
    @Relation(parentColumn = "id", entityColumn = "typeId") val fields: List<TypeFieldEntity>,
)
