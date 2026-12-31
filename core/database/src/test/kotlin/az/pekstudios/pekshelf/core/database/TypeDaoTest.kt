package az.pekstudios.pekshelf.core.database

import android.database.sqlite.SQLiteConstraintException
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.fail
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class TypeDaoTest {

    private val database = testDatabase()
    private val dao = database.typeDao()

    @After
    fun tearDown() = database.close()

    @Test
    fun `a type comes back with its fields`() = runTest {
        dao.save(carType, listOf(yearField, colorField))

        val saved = dao.all().first().single()

        assertThat(saved.type).isEqualTo(carType)
        assertThat(saved.fields).containsExactly(yearField, colorField)
    }

    @Test
    fun `saving again removes the fields that are gone`() = runTest {
        dao.save(carType, listOf(yearField, colorField))

        dao.save(carType, listOf(colorField))

        assertThat(dao.all().first().single().fields).containsExactly(colorField)
    }

    @Test
    fun `renaming a type keeps what the items say in its fields`() = runTest {
        dao.save(carType, listOf(yearField, colorField))
        database.collectionDao().save(carCollection)
        val year = ItemValueEntity("one", "year", "2024")
        database.itemDao().save(item("one"), emptyList(), listOf(year))

        dao.save(carType.copy(name = "Cars"), listOf(yearField, colorField))

        assertThat(database.itemDao().find("one")?.values).containsExactly(year)
    }

    @Test
    fun `a type with a collection cannot be deleted`() = runTest {
        dao.save(carType, emptyList())
        database.collectionDao().save(carCollection)

        try {
            dao.delete("cars")
            fail("The type was deleted")
        } catch (_: SQLiteConstraintException) {
            assertThat(dao.all().first()).hasSize(1)
        }
    }
}
