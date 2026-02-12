package com.example.mynotesapp.model

import androidx.room.ColumnInfo
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase

const val tableName = "notes"

@Entity(tableName = tableName)
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    @ColumnInfo(name = "title") val title: String,
    @ColumnInfo(name = "description") val description: String
)


@Dao
interface NotesDao {

    @Query("SELECT * FROM $tableName")
    suspend fun getAllNotes(): List<Note>

    @Delete
    suspend fun deletNote(note: Note) : Int

    @Insert
    suspend fun insertNote(note: Note) : Long
}

@Database(entities = [Note::class], version = 1)
abstract class NotesDB : RoomDatabase() {
    abstract fun notesDao(): NotesDao
}