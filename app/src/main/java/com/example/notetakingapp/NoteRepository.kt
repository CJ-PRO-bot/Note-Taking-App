package com.example.notetakingapp

object NoteRepository {

    val notes = mutableListOf<Note>()

    private var nextId = 1

    fun addNote(title: String, content: String) {

        val note = Note(
            id = nextId,
            title = title,
            content = content
        )

        notes.add(note)

        nextId++
    }

    fun updateNote(id: Int, title: String, content: String) {

        val note = notes.find { it.id == id }

        if (note != null) {
            note.title = title
            note.content = content
        }
    }

    fun deleteNote(note: Note) {
        notes.remove(note)
    }

    fun getNoteById(id: Int): Note? {
        return notes.find { it.id == id }
    }
}