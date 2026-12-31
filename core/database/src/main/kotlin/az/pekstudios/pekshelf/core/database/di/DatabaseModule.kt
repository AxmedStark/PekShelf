package az.pekstudios.pekshelf.core.database.di

import android.content.Context
import androidx.room.Room
import az.pekstudios.pekshelf.core.database.CollectionDao
import az.pekstudios.pekshelf.core.database.ItemDao
import az.pekstudios.pekshelf.core.database.PekShelfDatabase
import az.pekstudios.pekshelf.core.database.TypeDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): PekShelfDatabase =
        Room.databaseBuilder(context, PekShelfDatabase::class.java, "pekshelf_db").build()

    @Provides
    fun provideTypeDao(database: PekShelfDatabase): TypeDao = database.typeDao()

    @Provides
    fun provideCollectionDao(database: PekShelfDatabase): CollectionDao = database.collectionDao()

    @Provides
    fun provideItemDao(database: PekShelfDatabase): ItemDao = database.itemDao()
}
