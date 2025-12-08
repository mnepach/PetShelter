package com.example.petshelter.di

import android.content.Context
import androidx.room.Room
import com.example.petshelter.data.AdoptionRequestDao
import com.example.petshelter.data.AppDatabase
import com.example.petshelter.data.PetRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "petshelter_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideAdoptionRequestDao(database: AppDatabase): AdoptionRequestDao {
        return database.adoptionRequestDao()
    }

    @Provides
    @Singleton
    fun providePetRepository(adoptionRequestDao: AdoptionRequestDao): PetRepository {
        return PetRepository(adoptionRequestDao)
    }
}