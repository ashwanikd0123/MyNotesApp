package com.example.mynotesapp.di

import android.content.Context
import androidx.room.Room
import com.example.mynotesapp.model.NotesDB
import com.example.mynotesapp.model.NotesDao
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
    fun provideDatabase(@ApplicationContext context: Context) : NotesDB {
        return Room.databaseBuilder(context, NotesDB::class.java, "notes").build()
    }

    @Provides
    fun provideNotesDao(db: NotesDB) : NotesDao {
        return db.notesDao()
    }
}