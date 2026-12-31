package az.pekstudios.pekshelf.core.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        ItemTypeEntity::class,
        TypeFieldEntity::class,
        CollectionEntity::class,
        ItemEntity::class,
        ItemBarcodeEntity::class,
        ItemValueEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class PekShelfDatabase : RoomDatabase() {
    abstract fun typeDao(): TypeDao
    abstract fun collectionDao(): CollectionDao
    abstract fun itemDao(): ItemDao
}
