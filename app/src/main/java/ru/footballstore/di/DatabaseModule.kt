package ru.footballstore.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ru.footballstore.data.local.FootballStoreDatabase
import ru.footballstore.data.local.SavedProductDao
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FootballStoreDatabase =
        Room.databaseBuilder(context, FootballStoreDatabase::class.java, "football_store.db").build()

    @Provides
    fun provideSavedProductDao(database: FootballStoreDatabase): SavedProductDao =
        database.savedProductDao()
}
