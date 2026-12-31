package az.pekstudios.pekshelf.core.database

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider

internal fun testDatabase(): PekShelfDatabase = Room.inMemoryDatabaseBuilder(
    ApplicationProvider.getApplicationContext(),
    PekShelfDatabase::class.java,
).allowMainThreadQueries().build()

internal val carType = ItemTypeEntity(id = "cars", name = "Hot Wheels", icon = "car")
internal val yearField =
    TypeFieldEntity(id = "year", typeId = "cars", name = "Year", kind = "NUMBER", position = 0, isIdentity = false)
internal val colorField =
    TypeFieldEntity(id = "color", typeId = "cars", name = "Color", kind = "TEXT", position = 1, isIdentity = true)
internal val carCollection = CollectionEntity(id = "red", typeId = "cars", name = "Red cars")

internal fun item(id: String, name: String = "Bone Shaker", collectionId: String = "red") =
    ItemEntity(id = id, collectionId = collectionId, name = name, createdAt = 1)
