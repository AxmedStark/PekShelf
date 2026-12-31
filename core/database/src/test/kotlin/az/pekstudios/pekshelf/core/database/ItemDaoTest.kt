package az.pekstudios.pekshelf.core.database

import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ItemDaoTest {

    private val database = testDatabase()
    private val dao = database.itemDao()

    @Before
    fun setUp() = runTest {
        database.typeDao().save(carType, listOf(yearField, colorField))
        database.collectionDao().save(carCollection)
        database.collectionDao().save(CollectionEntity(id = "blue", typeId = "cars", name = "Blue cars"))
    }

    @After
    fun tearDown() = database.close()

    @Test
    fun `an item needs only a name, and there is one of it`() = runTest {
        dao.save(item("one"), emptyList(), emptyList())

        val saved = dao.find("one")

        assertThat(saved?.item?.name).isEqualTo("Bone Shaker")
        assertThat(saved?.item?.count).isEqualTo(1)
        assertThat(saved?.barcodes).isEmpty()
        assertThat(saved?.values).isEmpty()
    }

    @Test
    fun `an item keeps all its barcodes`() = runTest {
        dao.save(item("one"), listOf("111", "222"), emptyList())

        assertThat(dao.find("one")?.barcodes?.map { it.code }).containsExactly("111", "222")
    }

    @Test
    fun `changing an item removes the barcodes and values that are gone`() = runTest {
        dao.save(item("one"), listOf("111", "222"), listOf(ItemValueEntity("one", "year", "2024")))
        val red = ItemValueEntity("one", "color", "Red")

        dao.save(item("one", name = "Twin Mill"), listOf("222"), listOf(red))

        val saved = dao.find("one")
        assertThat(saved?.item?.name).isEqualTo("Twin Mill")
        assertThat(saved?.barcodes?.map { it.code }).containsExactly("222")
        assertThat(saved?.values).containsExactly(red)
    }

    @Test
    fun `a barcode finds every item that has it, because cars share one`() = runTest {
        dao.save(item("one"), listOf("111", "333"), emptyList())
        dao.save(item("two", collectionId = "blue"), listOf("111"), emptyList())
        dao.save(item("three"), listOf("222"), emptyList())

        val found = dao.withBarcode("111")

        assertThat(found.map { it.item.id }).containsExactly("one", "two")
        assertThat(found.first { it.item.id == "one" }.barcodes).hasSize(2)
    }

    @Test
    fun `a collection shows only its own items, the newest first`() = runTest {
        dao.save(item("old").copy(createdAt = 1), emptyList(), emptyList())
        dao.save(item("new").copy(createdAt = 2), emptyList(), emptyList())
        dao.save(item("other", collectionId = "blue"), emptyList(), emptyList())

        assertThat(dao.inCollection("red").first().map { it.item.id }).containsExactly("new", "old").inOrder()
    }

    @Test
    fun `a deleted item takes its barcodes with it`() = runTest {
        dao.save(item("one"), listOf("111"), emptyList())

        dao.delete("one")
        dao.save(item("one"), emptyList(), emptyList())

        assertThat(dao.find("one")?.barcodes).isEmpty()
        assertThat(dao.withBarcode("111")).isEmpty()
    }

    @Test
    fun `renaming a collection keeps its items`() = runTest {
        dao.save(item("one"), emptyList(), emptyList())

        database.collectionDao().save(carCollection.copy(name = "Favorites"))

        assertThat(database.collectionDao().all().first().map { it.name }).containsExactly("Blue cars", "Favorites")
        assertThat(dao.find("one")).isNotNull()
    }

    @Test
    fun `deleting a collection deletes only its own items`() = runTest {
        dao.save(item("one"), emptyList(), emptyList())
        dao.save(item("two", collectionId = "blue"), emptyList(), emptyList())

        database.collectionDao().delete("red")

        assertThat(dao.find("one")).isNull()
        assertThat(dao.find("two")).isNotNull()
    }
}
